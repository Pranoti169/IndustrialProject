
package com.velocity.insurance.restcontroller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.velocity.insurance.util.AddressResponse;
import com.velocity.insurance.util.ApiResponse;
import com.velocity.insurance.service.impl.UserAddressService;

@RestController
@RequestMapping("/api/v1/users")
public class UserAddressController {

    private final UserAddressService userAddressService;

    public UserAddressController(
            UserAddressService userAddressService) {

        this.userAddressService = userAddressService;
    }

    @GetMapping("/address/{userId}")
    public ResponseEntity<ApiResponse<List<AddressResponse>>>
            getUserAddresses(@PathVariable Integer userId) {

        List<AddressResponse> addresses =
                userAddressService.getUserAddresses(userId);

        ApiResponse<List<AddressResponse>> response =
                new ApiResponse<>("SUCCESS", addresses);

        return ResponseEntity.ok(response);
    }
}
