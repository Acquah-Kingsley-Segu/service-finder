package com.amalitech.SFNDR.service.impl;

import com.amalitech.SFNDR.dto.Response;
import com.amalitech.SFNDR.dto.SuccessResponse;
import com.amalitech.SFNDR.entity.Provider;
import com.amalitech.SFNDR.entity.ProviderService;
import com.amalitech.SFNDR.entity.UserAccount;
import com.amalitech.SFNDR.entity.enums.ProviderStatus;
import com.amalitech.SFNDR.payload.ProviderCreationRequest;
import com.amalitech.SFNDR.repository.ProviderRepository;
import com.amalitech.SFNDR.repository.ProviderServiceRepository;
import com.amalitech.SFNDR.repository.UserAccountRepository;
import com.amalitech.SFNDR.service.FileStorageService;
import com.amalitech.SFNDR.service.UserAccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

/**
 * Implementation of allowed logic(S) to the {@link com.amalitech.SFNDR.entity.UserAccount UserAccount} resource
 */
@Service
@RequiredArgsConstructor
public class UserAccountServiceImp implements UserAccountService {
    private final ProviderServiceRepository providerServiceRepository;
    private final FileStorageService fileStorageService;
    private final UserAccountRepository userAccountRepository;
    private final ProviderRepository providerRepository;

    /**
     * allows a user submit an application to be a provider
     *
     * @param accountUuid uuid of the account associated with the user
     * @param providerProfile details to create the provider service
     * @return a provider profile application
     * @throws IOException if image upload is unsuccessful
     */
    @Override
    public ResponseEntity<Response> registerAsPro(String accountUuid, ProviderCreationRequest providerProfile) throws IOException {
        /* fetch user account */
        UserAccount account = userAccountRepository.findByUuid(accountUuid).orElseThrow();

        /*  */
        Provider provider = providerRepository.save(Provider.builder()
                .businessName(providerProfile.getBusinessName())
                .status(ProviderStatus.UNDER_REVIEW)
                .account(account)
                .build());

        account.setIsProvider(true);
        account.setProvider(provider);
        userAccountRepository.save(account);

        String certificateURL = fileStorageService.uploadFile(providerProfile.getCertificateImage()).getBody().getData();
        String pastProject = fileStorageService.uploadFile(providerProfile.getPastProject()).getBody().getData();

        ProviderService service = providerServiceRepository.save(ProviderService.builder()
                .serviceCertificate(certificateURL)
                .image(pastProject)
                .experience(providerProfile.getExperience())
                .category(providerProfile.getCategory())
                .startCost(providerProfile.getStartCost())
                .provider(provider)
                .build());

        SuccessResponse responseBody = new SuccessResponse(HttpStatus.CREATED.value(), "Account is under review. You will be prompted when review ends.");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(responseBody.buildResponseBody(provider));
    }
}
