package dev.gustavvocruzz.walletX.service;

import dev.gustavvocruzz.walletX.dtos.request.UserFilterRequest;
import dev.gustavvocruzz.walletX.dtos.request.UserUpdateRequest;
import dev.gustavvocruzz.walletX.entity.User;
import dev.gustavvocruzz.walletX.entity.UserStatus;
import dev.gustavvocruzz.walletX.exceptions.UserNotFoundException;
import dev.gustavvocruzz.walletX.mapper.UserMapper;
import dev.gustavvocruzz.walletX.repositories.UserRepository;
import dev.gustavvocruzz.walletX.specification.UserSpecification;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {


    private final UserRepository repository;
    private final WalletService walletService;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;


    //TODO: ATUALIZAR USER
    //TODO: VALIDATIONS

    @Transactional
    public User createUser(User user){

        validateUser(user);

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        User savedUser = repository.save(user);

        walletService.createWallet(savedUser);

        return savedUser;
    }


    //Valida o usuario
    //TODO: Criar tratamento de excecoes

    private void validateUser(User user){
        if(repository.existsByDocument(user.getDocument())){
            throw new RuntimeException("There is already a registered user with this document.");
        }

        if(repository.existsByEmail(user.getEmail())){
            throw new RuntimeException("There is already a registered user with this e-mail.");
        }

        if(repository.existsByPhone(user.getPhone())){
            throw new RuntimeException("There is already a registered user with this phone.");
        }
    }

    public Page<User> getAllUsers(UserFilterRequest filter, Pageable pageable){
        return repository.findAll(UserSpecification.withFilters(filter), pageable);
    }

    public User getUserById(UUID id){
        return repository.findById(id)
                .orElseThrow(()-> new UserNotFoundException(id));
    }

    public User updateUser(UUID id, UserUpdateRequest request) {
        User user = repository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        userMapper.updateEntity(user,request);

        validateUpdate(user,id);

        return repository.save(user);

    }

    private void validateUpdate(User user, UUID id) {

        if (repository.existsByEmailAndIdNot(user.getEmail(), id)) {
            throw new RuntimeException("There is already a user with this email.");
        }

        if (repository.existsByPhoneAndIdNot(user.getPhone(), id)) {
            throw new RuntimeException("There is already a user with this phone.");
        }
    }

    public void deactivateUser(UUID uuid){
        var user = getUserById(uuid);
        user.setStatus(UserStatus.INACTIVE);
        repository.save(user);
    }


}
