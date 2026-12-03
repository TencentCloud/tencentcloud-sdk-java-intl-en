/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.antiddos.v20250903;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.antiddos.v20250903.models.*;

public class AntiddosClient extends AbstractClient{
    private static String endpoint = "antiddos.intl.tencentcloudapi.com";
    private static String service = "antiddos";
    private static String version = "2025-09-03";

    public AntiddosClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public AntiddosClient(Credential credential, String region, ClientProfile profile) {
        super(AntiddosClient.endpoint, AntiddosClient.version, credential, region, profile);
    }

    /**
     *<p>This API is used to create a DDoS Defender protection instance.</p><p>A protection instance is the basic unit that carries protection policies and protected resources in DDoS Defender. After creation, you can configure protection policies in the instance and bind cloud resources that need protection.</p><p><strong>Prerequisites:</strong> The current Tencent Cloud root account has subscribed to a DDoS Defender plan. For details, see <a href="https://www.tencentcloud.com/document/product/297/137989?from_cn_redirect=1">Purchase Guide</a>.</p>
     * @param req CreateProtectionRequest
     * @return CreateProtectionResponse
     * @throws TencentCloudSDKException
     */
    public CreateProtectionResponse CreateProtection(CreateProtectionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateProtection", CreateProtectionResponse.class);
    }

    /**
     *<p>This API is used to delete a protection instance.</p>
<p>After deletion, the protection instance and its bound protection policies will no longer take effect. Ensure that no protected resources are in use in the protection instance, or rebind the protected resources to another protection instance in advance.</p>
     * @param req DeleteProtectionRequest
     * @return DeleteProtectionResponse
     * @throws TencentCloudSDKException
     */
    public DeleteProtectionResponse DeleteProtection(DeleteProtectionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteProtection", DeleteProtectionResponse.class);
    }

    /**
     *Query block unblock records and unblocking quota info.
     * @param req DescribeDDoSBlockRecordsRequest
     * @return DescribeDDoSBlockRecordsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDDoSBlockRecordsResponse DescribeDDoSBlockRecords(DescribeDDoSBlockRecordsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDDoSBlockRecords", DescribeDDoSBlockRecordsResponse.class);
    }

    /**
     *<p>This API is used to query the details of L3/4 DDoS protection policies under a protection instance by instance ID.</p>
     * @param req DescribeDDoSProtectionPolicyRequest
     * @return DescribeDDoSProtectionPolicyResponse
     * @throws TencentCloudSDKException
     */
    public DescribeDDoSProtectionPolicyResponse DescribeDDoSProtectionPolicy(DescribeDDoSProtectionPolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeDDoSProtectionPolicy", DescribeDDoSProtectionPolicyResponse.class);
    }

    /**
     *<p>This API is used to query the protected resources bound to a protection instance by the protection instance ID. Pagination and filtering by resource type are supported.</p>
     * @param req DescribeProtectionResourcesRequest
     * @return DescribeProtectionResourcesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProtectionResourcesResponse DescribeProtectionResources(DescribeProtectionResourcesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProtectionResources", DescribeProtectionResourcesResponse.class);
    }

    /**
     *<p>This API is used to query the DDoS Defender protection instances that the current account has permission to access by filter conditions, with pagination supported.</p>
     * @param req DescribeProtectionsRequest
     * @return DescribeProtectionsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeProtectionsResponse DescribeProtections(DescribeProtectionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeProtections", DescribeProtectionsResponse.class);
    }

    /**
     *<p>This API is used to query the DDoS Defender protection instance currently bound to a cloud resource by the six-segment resource format.</p>
     * @param req DescribeResourceProtectionsRequest
     * @return DescribeResourceProtectionsResponse
     * @throws TencentCloudSDKException
     */
    public DescribeResourceProtectionsResponse DescribeResourceProtections(DescribeResourceProtectionsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeResourceProtections", DescribeResourceProtectionsResponse.class);
    }

    /**
     *<p>This API is used to modify the L3/4 DDoS protection policy of a protection instance by the protection instance ID.</p>
     * @param req ModifyDDoSProtectionPolicyRequest
     * @return ModifyDDoSProtectionPolicyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyDDoSProtectionPolicyResponse ModifyDDoSProtectionPolicy(ModifyDDoSProtectionPolicyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyDDoSProtectionPolicy", ModifyDDoSProtectionPolicyResponse.class);
    }

    /**
     *This API is used to modify a protection instance. You can modify the name of the protection instance.
     * @param req ModifyProtectionRequest
     * @return ModifyProtectionResponse
     * @throws TencentCloudSDKException
     */
    public ModifyProtectionResponse ModifyProtection(ModifyProtectionRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyProtection", ModifyProtectionResponse.class);
    }

    /**
     *<p>This API is used to modify the protected resources of a protection instance.</p><p>This API is used to add, replace, or remove protected resources (that is, cloud resources bound to the instance for protection) in a protection instance.</p>
     * @param req ModifyProtectionResourceRequest
     * @return ModifyProtectionResourceResponse
     * @throws TencentCloudSDKException
     */
    public ModifyProtectionResourceResponse ModifyProtectionResource(ModifyProtectionResourceRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyProtectionResource", ModifyProtectionResourceResponse.class);
    }

    /**
     *Apply for unblocking resources. You can obtain the unblocking status of resources through the DescribeDDoSBlockRecords API.
     * @param req UnblockResourcesRequest
     * @return UnblockResourcesResponse
     * @throws TencentCloudSDKException
     */
    public UnblockResourcesResponse UnblockResources(UnblockResourcesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "UnblockResources", UnblockResourcesResponse.class);
    }

}
