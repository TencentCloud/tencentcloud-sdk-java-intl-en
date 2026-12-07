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
package com.tencentcloudapi.vod.v20240718;

import java.lang.reflect.Type;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.AbstractClient;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.JsonResponseModel;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.vod.v20240718.models.*;

public class VodClient extends AbstractClient{
    private static String endpoint = "vod.intl.tencentcloudapi.com";
    private static String service = "vod";
    private static String version = "2024-07-18";

    public VodClient(Credential credential, String region) {
        this(credential, region, new ClientProfile());
    }

    public VodClient(Credential credential, String region, ClientProfile profile) {
        super(VodClient.endpoint, VodClient.version, credential, region, profile);
    }

    /**
     *Create an incremental migration policy.
     * @param req CreateIncrementalMigrationStrategyRequest
     * @return CreateIncrementalMigrationStrategyResponse
     * @throws TencentCloudSDKException
     */
    public CreateIncrementalMigrationStrategyResponse CreateIncrementalMigrationStrategy(CreateIncrementalMigrationStrategyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateIncrementalMigrationStrategy", CreateIncrementalMigrationStrategyResponse.class);
    }

    /**
     *This API is used to create a bucket for professional edition applications.

Note:
-This interface is only used for professional applications.
-When a customer creates a professional edition application for video-on-demand (VOD), the system default enables storage in partial regions for customers. If users need to enable storage in other regions, they can use this API.
-You can query ALL storage regions and regions of the storage bucket that have already been enabled via the [DescribeStorageRegions](https://www.tencentcloud.com/document/product/266/72480?from_cn_redirect=1) API.
     * @param req CreateStorageRequest
     * @return CreateStorageResponse
     * @throws TencentCloudSDKException
     */
    public CreateStorageResponse CreateStorage(CreateStorageRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateStorage", CreateStorageResponse.class);
    }

    /**
     *This API is used to generate temporary access credentials for professional applications based on specified policies, such as temporary credentials for client upload.
     * @param req CreateStorageCredentialsRequest
     * @return CreateStorageCredentialsResponse
     * @throws TencentCloudSDKException
     */
    public CreateStorageCredentialsResponse CreateStorageCredentials(CreateStorageCredentialsRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "CreateStorageCredentials", CreateStorageCredentialsResponse.class);
    }

    /**
     *Delete an incremental migration policy.
     * @param req DeleteIncrementalMigrationStrategyRequest
     * @return DeleteIncrementalMigrationStrategyResponse
     * @throws TencentCloudSDKException
     */
    public DeleteIncrementalMigrationStrategyResponse DeleteIncrementalMigrationStrategy(DeleteIncrementalMigrationStrategyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DeleteIncrementalMigrationStrategy", DeleteIncrementalMigrationStrategyResponse.class);
    }

    /**
     *Query incremental migration policy information.
     * @param req DescribeIncrementalMigrationStrategyInfosRequest
     * @return DescribeIncrementalMigrationStrategyInfosResponse
     * @throws TencentCloudSDKException
     */
    public DescribeIncrementalMigrationStrategyInfosResponse DescribeIncrementalMigrationStrategyInfos(DescribeIncrementalMigrationStrategyInfosRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeIncrementalMigrationStrategyInfos", DescribeIncrementalMigrationStrategyInfosResponse.class);
    }

    /**
     *This API is used to query bucket info in the professional application and simultaneously support paging query.

Note:
-This interface is only used for professional applications.
     * @param req DescribeStorageRequest
     * @return DescribeStorageResponse
     * @throws TencentCloudSDKException
     */
    public DescribeStorageResponse DescribeStorage(DescribeStorageRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "DescribeStorage", DescribeStorageResponse.class);
    }

    /**
     *Create an incremental migration policy.
     * @param req ModifyIncrementalMigrationStrategyRequest
     * @return ModifyIncrementalMigrationStrategyResponse
     * @throws TencentCloudSDKException
     */
    public ModifyIncrementalMigrationStrategyResponse ModifyIncrementalMigrationStrategy(ModifyIncrementalMigrationStrategyRequest req) throws TencentCloudSDKException{
        req.setSkipSign(false);
        return this.internalRequest(req, "ModifyIncrementalMigrationStrategy", ModifyIncrementalMigrationStrategyResponse.class);
    }

}
