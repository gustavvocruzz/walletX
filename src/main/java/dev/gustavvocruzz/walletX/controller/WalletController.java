package dev.gustavvocruzz.walletX.controller;

import dev.gustavvocruzz.walletX.dtos.response.WalletResponse;
import dev.gustavvocruzz.walletX.mapper.WalletMapper;
import dev.gustavvocruzz.walletX.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;


import java.util.UUID;

@RestController
@RequestMapping("/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;
    private final WalletMapper walletMapper;


    @GetMapping
    public Page<WalletResponse> getAllWallets(
            @PageableDefault(size = 20) Pageable pageable){
        return walletService.getAllWallets(pageable)
                .map(walletMapper::toResponse);
    }

    @GetMapping("/{id}")
    public WalletResponse getWalletById(@PathVariable UUID id){
        var wallet = walletService.getWalletById(id);
        return walletMapper.toResponse(wallet);
    }

    @GetMapping("/user/{userId}")
    public WalletResponse getWalletByUserId(@PathVariable UUID userId){
        var wallet = walletService.getWalletByUserId(userId);
        return walletMapper.toResponse(wallet);
    }


    @PatchMapping("/{id}/block")
    public WalletResponse blockWalletById(@PathVariable UUID id){
     var wallet=walletService.blockWalletById(id);
     return walletMapper.toResponse(wallet);
    }

    @PatchMapping("user/{id}/block")
    public WalletResponse blockWalletByUserId(@PathVariable UUID id){

        var wallet = walletService.blockWalletByUserId(id);

        return walletMapper.toResponse(wallet);
    }

}
