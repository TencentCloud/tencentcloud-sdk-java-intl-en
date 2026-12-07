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
package com.tencentcloudapi.vod.v20240718.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateStorageCredentialsRequest extends AbstractModel {

    /**
    * <p><b>VOD pro edition <a href="/document/product/266/14574?from_cn_redirect=1">application</a> ID.</b></p>
    */
    @SerializedName("SubAppId")
    @Expose
    private Long SubAppId;

    /**
    * <p>After assembling the policy according to the syntax below, serialize it into a string, then URL Encode it, and use the result as the Policy field input parameter. The server will URL Decode this field and grant temporary access credential permissions according to the parsed policy. Please pass in the parameters according to standards.<br>Note:<br>1. For policy syntax, refer to <a href="/document/product/598/10603">Access Management Policy</a>.<br>2. The policy cannot contain the principal element.<br>3. The action element of the policy only supports: <li>name/vod:PutObject;</li><li>name/vod:ListParts;</li><li>name/vod:PostObject;</li><li>name/vod:InitiateMultipartUpload;</li><li>name/vod:UploadPart;</li><li>name/vod:CompleteMultipartUpload;</li><li>name/vod:AbortMultipartUpload;</li><li>name/vod:ListMultipartUploads;</li>4. The resource element of the policy is filled in the format: <code>qcs::vod:[storage region]:uid/[account AppID]:prefix//[VOD application ID]/[bucket ID]/[storage path]</code>, where the storage region, account AppID, VOD application ID, bucket ID, and storage path should be filled in as needed. Other content cannot be modified. For example: <code>qcs:ap-chongqing:vod::uid/1231456789:prefix//1234567890/2ceds3ew323w3mu/file_path</code>.</p>
    */
    @SerializedName("Policy")
    @Expose
    private String Policy;

    /**
    * <p>Specify the validity period of the temporary certificate. Unit: seconds.<br>Default: 1800 seconds. Maximum: 129600 seconds.</p>
    */
    @SerializedName("DurationSeconds")
    @Expose
    private Long DurationSeconds;

    /**
     * Get <p><b>VOD pro edition <a href="/document/product/266/14574?from_cn_redirect=1">application</a> ID.</b></p> 
     * @return SubAppId <p><b>VOD pro edition <a href="/document/product/266/14574?from_cn_redirect=1">application</a> ID.</b></p>
     */
    public Long getSubAppId() {
        return this.SubAppId;
    }

    /**
     * Set <p><b>VOD pro edition <a href="/document/product/266/14574?from_cn_redirect=1">application</a> ID.</b></p>
     * @param SubAppId <p><b>VOD pro edition <a href="/document/product/266/14574?from_cn_redirect=1">application</a> ID.</b></p>
     */
    public void setSubAppId(Long SubAppId) {
        this.SubAppId = SubAppId;
    }

    /**
     * Get <p>After assembling the policy according to the syntax below, serialize it into a string, then URL Encode it, and use the result as the Policy field input parameter. The server will URL Decode this field and grant temporary access credential permissions according to the parsed policy. Please pass in the parameters according to standards.<br>Note:<br>1. For policy syntax, refer to <a href="/document/product/598/10603">Access Management Policy</a>.<br>2. The policy cannot contain the principal element.<br>3. The action element of the policy only supports: <li>name/vod:PutObject;</li><li>name/vod:ListParts;</li><li>name/vod:PostObject;</li><li>name/vod:InitiateMultipartUpload;</li><li>name/vod:UploadPart;</li><li>name/vod:CompleteMultipartUpload;</li><li>name/vod:AbortMultipartUpload;</li><li>name/vod:ListMultipartUploads;</li>4. The resource element of the policy is filled in the format: <code>qcs::vod:[storage region]:uid/[account AppID]:prefix//[VOD application ID]/[bucket ID]/[storage path]</code>, where the storage region, account AppID, VOD application ID, bucket ID, and storage path should be filled in as needed. Other content cannot be modified. For example: <code>qcs:ap-chongqing:vod::uid/1231456789:prefix//1234567890/2ceds3ew323w3mu/file_path</code>.</p> 
     * @return Policy <p>After assembling the policy according to the syntax below, serialize it into a string, then URL Encode it, and use the result as the Policy field input parameter. The server will URL Decode this field and grant temporary access credential permissions according to the parsed policy. Please pass in the parameters according to standards.<br>Note:<br>1. For policy syntax, refer to <a href="/document/product/598/10603">Access Management Policy</a>.<br>2. The policy cannot contain the principal element.<br>3. The action element of the policy only supports: <li>name/vod:PutObject;</li><li>name/vod:ListParts;</li><li>name/vod:PostObject;</li><li>name/vod:InitiateMultipartUpload;</li><li>name/vod:UploadPart;</li><li>name/vod:CompleteMultipartUpload;</li><li>name/vod:AbortMultipartUpload;</li><li>name/vod:ListMultipartUploads;</li>4. The resource element of the policy is filled in the format: <code>qcs::vod:[storage region]:uid/[account AppID]:prefix//[VOD application ID]/[bucket ID]/[storage path]</code>, where the storage region, account AppID, VOD application ID, bucket ID, and storage path should be filled in as needed. Other content cannot be modified. For example: <code>qcs:ap-chongqing:vod::uid/1231456789:prefix//1234567890/2ceds3ew323w3mu/file_path</code>.</p>
     */
    public String getPolicy() {
        return this.Policy;
    }

    /**
     * Set <p>After assembling the policy according to the syntax below, serialize it into a string, then URL Encode it, and use the result as the Policy field input parameter. The server will URL Decode this field and grant temporary access credential permissions according to the parsed policy. Please pass in the parameters according to standards.<br>Note:<br>1. For policy syntax, refer to <a href="/document/product/598/10603">Access Management Policy</a>.<br>2. The policy cannot contain the principal element.<br>3. The action element of the policy only supports: <li>name/vod:PutObject;</li><li>name/vod:ListParts;</li><li>name/vod:PostObject;</li><li>name/vod:InitiateMultipartUpload;</li><li>name/vod:UploadPart;</li><li>name/vod:CompleteMultipartUpload;</li><li>name/vod:AbortMultipartUpload;</li><li>name/vod:ListMultipartUploads;</li>4. The resource element of the policy is filled in the format: <code>qcs::vod:[storage region]:uid/[account AppID]:prefix//[VOD application ID]/[bucket ID]/[storage path]</code>, where the storage region, account AppID, VOD application ID, bucket ID, and storage path should be filled in as needed. Other content cannot be modified. For example: <code>qcs:ap-chongqing:vod::uid/1231456789:prefix//1234567890/2ceds3ew323w3mu/file_path</code>.</p>
     * @param Policy <p>After assembling the policy according to the syntax below, serialize it into a string, then URL Encode it, and use the result as the Policy field input parameter. The server will URL Decode this field and grant temporary access credential permissions according to the parsed policy. Please pass in the parameters according to standards.<br>Note:<br>1. For policy syntax, refer to <a href="/document/product/598/10603">Access Management Policy</a>.<br>2. The policy cannot contain the principal element.<br>3. The action element of the policy only supports: <li>name/vod:PutObject;</li><li>name/vod:ListParts;</li><li>name/vod:PostObject;</li><li>name/vod:InitiateMultipartUpload;</li><li>name/vod:UploadPart;</li><li>name/vod:CompleteMultipartUpload;</li><li>name/vod:AbortMultipartUpload;</li><li>name/vod:ListMultipartUploads;</li>4. The resource element of the policy is filled in the format: <code>qcs::vod:[storage region]:uid/[account AppID]:prefix//[VOD application ID]/[bucket ID]/[storage path]</code>, where the storage region, account AppID, VOD application ID, bucket ID, and storage path should be filled in as needed. Other content cannot be modified. For example: <code>qcs:ap-chongqing:vod::uid/1231456789:prefix//1234567890/2ceds3ew323w3mu/file_path</code>.</p>
     */
    public void setPolicy(String Policy) {
        this.Policy = Policy;
    }

    /**
     * Get <p>Specify the validity period of the temporary certificate. Unit: seconds.<br>Default: 1800 seconds. Maximum: 129600 seconds.</p> 
     * @return DurationSeconds <p>Specify the validity period of the temporary certificate. Unit: seconds.<br>Default: 1800 seconds. Maximum: 129600 seconds.</p>
     */
    public Long getDurationSeconds() {
        return this.DurationSeconds;
    }

    /**
     * Set <p>Specify the validity period of the temporary certificate. Unit: seconds.<br>Default: 1800 seconds. Maximum: 129600 seconds.</p>
     * @param DurationSeconds <p>Specify the validity period of the temporary certificate. Unit: seconds.<br>Default: 1800 seconds. Maximum: 129600 seconds.</p>
     */
    public void setDurationSeconds(Long DurationSeconds) {
        this.DurationSeconds = DurationSeconds;
    }

    public CreateStorageCredentialsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateStorageCredentialsRequest(CreateStorageCredentialsRequest source) {
        if (source.SubAppId != null) {
            this.SubAppId = new Long(source.SubAppId);
        }
        if (source.Policy != null) {
            this.Policy = new String(source.Policy);
        }
        if (source.DurationSeconds != null) {
            this.DurationSeconds = new Long(source.DurationSeconds);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SubAppId", this.SubAppId);
        this.setParamSimple(map, prefix + "Policy", this.Policy);
        this.setParamSimple(map, prefix + "DurationSeconds", this.DurationSeconds);

    }
}

