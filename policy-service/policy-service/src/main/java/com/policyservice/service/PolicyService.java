package com.policyservice.service;


import com.policyservice.dto.PolicyRequest;
import com.policyservice.dto.PolicyResponse;

import java.util.List;

public interface PolicyService {
    PolicyResponse createPolicy(PolicyRequest request);
    PolicyResponse getByPolicyNumber(String policyNumber);
    PolicyResponse updatePolicy(String policyNumber, PolicyRequest request);
    List<PolicyResponse> listAll();
    void deleteByPolicyNumber(String policyNumber);
}

