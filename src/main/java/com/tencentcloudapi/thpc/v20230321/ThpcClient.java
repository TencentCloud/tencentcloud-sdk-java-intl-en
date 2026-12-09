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
package com.tencentcloudapi.thpc.v20230321;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.thpc.v20230321.models.*;

public class ThpcClient extends AbstractClient{
    private static String endpoint = "thpc.intl.tencentcloudapi.com";
    private static String service = "thpc";
    private static String version = "2023-03-21";

    public ThpcClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public ThpcClient(Credential credential, String region, ClientProfile profile) {
        super(ThpcClient.endpoint, ThpcClient.version, credential, region, profile);
    }

    /**
     *This API is used to create workspaces.
     * @param req CreateWorkspacesRequest
     * @return CreateWorkspacesResponse
     * @throws TencentCloudSDKException
     */
    public CreateWorkspacesResponse CreateWorkspaces(CreateWorkspacesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateWorkspaces", CreateWorkspacesResponse.class);
    }

    /**
     *This API is used to query the workspace list.
     * @param req DescribeWorkspacesRequest
     * @return DescribeWorkspacesResponse
     * @throws TencentCloudSDKException
     */
    public DescribeWorkspacesResponse DescribeWorkspaces(DescribeWorkspacesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeWorkspaces", DescribeWorkspacesResponse.class);
    }

    /**
     *This API is used to query the price of converting pay-as-you-go workspaces to monthly subscription. It does not create orders or change resources.
     * @param req InquirePriceModifyWorkspacesChargeTypeRequest
     * @return InquirePriceModifyWorkspacesChargeTypeResponse
     * @throws TencentCloudSDKException
     */
    public InquirePriceModifyWorkspacesChargeTypeResponse InquirePriceModifyWorkspacesChargeType(InquirePriceModifyWorkspacesChargeTypeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "InquirePriceModifyWorkspacesChargeType", InquirePriceModifyWorkspacesChargeTypeResponse.class);
    }

    /**
     *This API is used to modify workspace attributes. Currently, only the workspace name can be modified.
     * @param req ModifyWorkspacesAttributeRequest
     * @return ModifyWorkspacesAttributeResponse
     * @throws TencentCloudSDKException
     */
    public ModifyWorkspacesAttributeResponse ModifyWorkspacesAttribute(ModifyWorkspacesAttributeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyWorkspacesAttribute", ModifyWorkspacesAttributeResponse.class);
    }

    /**
     *This API is used to submit an order for converting a pay-as-you-go workspace to monthly subscription. Only workspaces in the ONLINE state with the POSTPAID_BY_HOUR billing mode are supported.
     * @param req ModifyWorkspacesChargeTypeRequest
     * @return ModifyWorkspacesChargeTypeResponse
     * @throws TencentCloudSDKException
     */
    public ModifyWorkspacesChargeTypeResponse ModifyWorkspacesChargeType(ModifyWorkspacesChargeTypeRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyWorkspacesChargeType", ModifyWorkspacesChargeTypeResponse.class);
    }

    /**
     *This API is used to modify the attributes of a workspace. Currently, only the name of a workspace can be modified.
     * @param req ModifyWorkspacesRenewFlagRequest
     * @return ModifyWorkspacesRenewFlagResponse
     * @throws TencentCloudSDKException
     */
    public ModifyWorkspacesRenewFlagResponse ModifyWorkspacesRenewFlag(ModifyWorkspacesRenewFlagRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyWorkspacesRenewFlag", ModifyWorkspacesRenewFlagResponse.class);
    }

    /**
     *This API is used to actively return workspaces.
     * @param req TerminateWorkspacesRequest
     * @return TerminateWorkspacesResponse
     * @throws TencentCloudSDKException
     */
    public TerminateWorkspacesResponse TerminateWorkspaces(TerminateWorkspacesRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "TerminateWorkspaces", TerminateWorkspacesResponse.class);
    }

}
