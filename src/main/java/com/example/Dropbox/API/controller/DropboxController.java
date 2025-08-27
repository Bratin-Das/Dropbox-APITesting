package com.example.Dropbox.API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.Dropbox.API.config.SSLUtil;
@RestController
@RequestMapping("/dropbox")
public class DropboxController {

    private static final String DROPBOX_API_URL = "https://api.dropboxapi.com/2/team/members/list_v2";
    private static final String ACCESS_TOKEN = "sl.u.AF9h_PCZtFeDtTi-2ZeZe_poU5km8XmyvCKCkCAZA5LU71crWqwZHyss1CqnnATp_FtfFTQ38mbtVLSF61QwdYC3ptOIumPrNgcRqA1r7dDeJk1VUwElIJMCqgqxcuWhWMoX42Caxuta-fLHb_xAek1r7jj27cVNWxLjJ8l4H_X_7mTEIr3lk2eOA7OpEeKGNYqaN5GU3L96WCIar3jyzXMF01altezfbPVfLZs91FaapUOADvFcZIRVB7QUrqIqdUcq5RWICT8mN9hLDreOFBVE8tjP1oE904o9QzQPUWPpmtz-j4knvee7AhCzJMtXi0FyU2ShehwLSMhUxFGBMDbTfEMD8VJP46o2fvpW0YmpjpWCUseZsWxd8ifsUiBCJxaTCtiReYmb0ZtxloEJuqMycmBix7oRuTFziJq-pP9sIs_19xW3cpbobvu8Y7W1wOnBJ2yhEM0CiuFaTVqmVwkF1vFasLXFf1eYFbNXEl5gzDRIz_FaMRgwVXZQrz8xr-SWGB0cOpMtkvSax8vm29pyn3JvfaqQHk0QSChPZwD8Gb3yGXicL6CdQTliYv4Wu4QDhIMSO3T1vBbDOJGrO2l6q15OqlWIPc5Z1EZ9M-42G8uhNg7q7czoWDKqkelmz-OQoqiKpX6kDcKXeA5JB3dpEzpdTrWUSlMAIxeSE7WXc26w127WLkdDxpikX20UUEfGtsVYLKc9BdZQxwCWb6rkjYdyFCFsx3ZcKIW_AEuVBAldTZ45c4ygcLWHtb-RfKObPRq058oWv82XmZc6QtehynwKbOAKFM73RV0U-FD3ezJEbm0lVStiiXvcYMiZXf4MtMcjSDOZN6MCQzU30wsXywENdfkNibgXwEOrqvlsEnoFqTW107ITzGeHN3yUp3pcTN_EG8RrOeCy9Qk8ROcYRSsm4IytIXLGUTVfyqWdt0GkHq4a_SZKPHm_0L-XLXy9fGDE_BBswfY2vxRWrVkkaduPyiLpTa7K0130sJXINpB1ELaFPpOPq5w0NXIEiGQLWEBRIxZX8ChuoutHxO3ixQ0K4Y4e7ZKayIdFztAtsd5Vk0RffTGmPdQZH6_HvNyHE2WqjgyDVDjAbL_G_a6XwLuVbHLQror7bwcISGYe676CD7-JoUDk4OKsZUjEAW4";
    
    @Autowired
    private RestTemplate restTemplate;
    @GetMapping("/members")  
    public ResponseEntity<String> listMembers() throws Exception {
    	 SSLUtil.disableSSLVerification(); 

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + ACCESS_TOKEN);
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Dropbox expects POST with an empty body {}
        HttpEntity<String> request = new HttpEntity<>("{}", headers);

        ResponseEntity<String> response = restTemplate.exchange(
                DROPBOX_API_URL,
                HttpMethod.POST,
                request,
                String.class
        );

        return response;
    }
}
