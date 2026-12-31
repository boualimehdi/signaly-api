package com.signaly.signalyapi.restapi.controller;

import com.signaly.signalyapi.restapi.adapter.AccountAdapter;
import com.signaly.signalyapi.restapi.dto.input.AccountInput;
import com.signaly.signalyapi.restapi.dto.response.AccountResponse;
import com.signaly.signalyapi.restapi.exception.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Comptes", description = "Gestion des comptes")
@ApiResponse(responseCode = "401", description = "Missing or invalid token",
        content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
@ApiResponse(responseCode = "403", description = "Insufficient role",
        content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
@ApiResponse(responseCode = "500", description = "Erreur interne",
        content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
@RestController
@RequestMapping("/api/accounts")
@PreAuthorize("hasAnyRole('SIGNALY_USER', 'SIGNALY_ADMIN')")
@Slf4j
@RequiredArgsConstructor
public class AccountController {

    private final AccountAdapter accountAdapter;

    @Operation(summary = "Créer un compte")
    @ApiResponse(responseCode = "201", description = "Compte créé")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse create(@RequestBody AccountInput input) {
        log.info("Received request to create an account");
        return accountAdapter.create(input);
    }

    @Operation(summary = "Récupérer un compte par son identifiant")
    @ApiResponse(responseCode = "200", description = "Compte trouvé")
    @ApiResponse(responseCode = "404", description = "Compte introuvable",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    public AccountResponse findById(@Parameter(description = "Identifiant du compte") @PathVariable Long id) {
        log.info("Received request to get account with id {}", id);
        return accountAdapter.findById(id);
    }

    @Operation(summary = "Lister tous les comptes")
    @ApiResponse(responseCode = "200", description = "Liste des comptes")
    @GetMapping
    public List<AccountResponse> findAll() {
        log.info("Received request to list all accounts");
        return accountAdapter.findAll();
    }

    @Operation(summary = "Modifier un compte")
    @ApiResponse(responseCode = "200", description = "Compte modifié")
    @ApiResponse(responseCode = "404", description = "Compte introuvable",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping("/{id}")
    public AccountResponse update(@Parameter(description = "Identifiant du compte") @PathVariable Long id, @RequestBody AccountInput input) {
        log.info("Received request to update account with id {}", id);
        return accountAdapter.update(id, input);
    }

    @Operation(summary = "Supprimer un compte")
    @ApiResponse(responseCode = "204", description = "Compte supprimé")
    @ApiResponse(responseCode = "404", description = "Compte introuvable",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorResponse.class)))
    @PreAuthorize("hasRole('SIGNALY_ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@Parameter(description = "Identifiant du compte") @PathVariable Long id) {
        log.info("Received request to delete account with id {}", id);
        accountAdapter.deleteById(id);
    }
}
