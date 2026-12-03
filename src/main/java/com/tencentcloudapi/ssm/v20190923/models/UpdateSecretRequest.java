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
package com.tencentcloudapi.ssm.v20190923.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateSecretRequest extends AbstractModel {

    /**
    * <p>Specifies the name of the credential content to update.</p>
    */
    @SerializedName("SecretName")
    @Expose
    private String SecretName;

    /**
    * <p>Specifies the existing version number whose content is to be updated or version label is to be set. This parameter is required.</p><p>If VersionStage is specified, the label is migrated to this version. If the target version does not exist, ResourceNotFound is returned. If the credential is in the PendingCreate or CreateFailed state, FailedOperation is returned.</p>
    */
    @SerializedName("VersionId")
    @Expose
    private String VersionId;

    /**
    * <p>New binary credential content, which must be Base64-encoded. Only custom credentials support content update through this API.</p><p>Input limits: If VersionStage is not specified, one and only one of SecretString and SecretBinary must be non-empty. If VersionStage is specified, both can be omitted to only migrate the label, but they cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, both fields must be omitted.</p>
    */
    @SerializedName("SecretBinary")
    @Expose
    private String SecretBinary;

    /**
    * <p>New text credential content, which does not need to be Base64-encoded. Only custom credentials support content update through this API.</p><p>Input limits: If VersionStage is not specified, one and only one of SecretString and SecretBinary must be non-empty. If VersionStage is specified, both can be omitted to only migrate the label, but they cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, both fields must be omitted.</p>
    */
    @SerializedName("SecretString")
    @Expose
    private String SecretString;

    /**
    * <p>Sets or migrates the Stage_Current label to the existing version specified by VersionId. This parameter is case-sensitive.</p><p>Input limits: This parameter supports custom credentials, cloud product credentials, and Redis/MongoDB credentials. VersionId is required.</p><p>For custom credentials, you can set only the label or update the content at the same time. SecretString and SecretBinary cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, only label operations are supported, and both content fields must be omitted. The label is bound to the version number, and the original rotation process remains unchanged. Binding a historical version does not guarantee that the account and password are still valid.</p>
    */
    @SerializedName("VersionStage")
    @Expose
    private String VersionStage;

    /**
     * Get <p>Specifies the name of the credential content to update.</p> 
     * @return SecretName <p>Specifies the name of the credential content to update.</p>
     */
    public String getSecretName() {
        return this.SecretName;
    }

    /**
     * Set <p>Specifies the name of the credential content to update.</p>
     * @param SecretName <p>Specifies the name of the credential content to update.</p>
     */
    public void setSecretName(String SecretName) {
        this.SecretName = SecretName;
    }

    /**
     * Get <p>Specifies the existing version number whose content is to be updated or version label is to be set. This parameter is required.</p><p>If VersionStage is specified, the label is migrated to this version. If the target version does not exist, ResourceNotFound is returned. If the credential is in the PendingCreate or CreateFailed state, FailedOperation is returned.</p> 
     * @return VersionId <p>Specifies the existing version number whose content is to be updated or version label is to be set. This parameter is required.</p><p>If VersionStage is specified, the label is migrated to this version. If the target version does not exist, ResourceNotFound is returned. If the credential is in the PendingCreate or CreateFailed state, FailedOperation is returned.</p>
     */
    public String getVersionId() {
        return this.VersionId;
    }

    /**
     * Set <p>Specifies the existing version number whose content is to be updated or version label is to be set. This parameter is required.</p><p>If VersionStage is specified, the label is migrated to this version. If the target version does not exist, ResourceNotFound is returned. If the credential is in the PendingCreate or CreateFailed state, FailedOperation is returned.</p>
     * @param VersionId <p>Specifies the existing version number whose content is to be updated or version label is to be set. This parameter is required.</p><p>If VersionStage is specified, the label is migrated to this version. If the target version does not exist, ResourceNotFound is returned. If the credential is in the PendingCreate or CreateFailed state, FailedOperation is returned.</p>
     */
    public void setVersionId(String VersionId) {
        this.VersionId = VersionId;
    }

    /**
     * Get <p>New binary credential content, which must be Base64-encoded. Only custom credentials support content update through this API.</p><p>Input limits: If VersionStage is not specified, one and only one of SecretString and SecretBinary must be non-empty. If VersionStage is specified, both can be omitted to only migrate the label, but they cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, both fields must be omitted.</p> 
     * @return SecretBinary <p>New binary credential content, which must be Base64-encoded. Only custom credentials support content update through this API.</p><p>Input limits: If VersionStage is not specified, one and only one of SecretString and SecretBinary must be non-empty. If VersionStage is specified, both can be omitted to only migrate the label, but they cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, both fields must be omitted.</p>
     */
    public String getSecretBinary() {
        return this.SecretBinary;
    }

    /**
     * Set <p>New binary credential content, which must be Base64-encoded. Only custom credentials support content update through this API.</p><p>Input limits: If VersionStage is not specified, one and only one of SecretString and SecretBinary must be non-empty. If VersionStage is specified, both can be omitted to only migrate the label, but they cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, both fields must be omitted.</p>
     * @param SecretBinary <p>New binary credential content, which must be Base64-encoded. Only custom credentials support content update through this API.</p><p>Input limits: If VersionStage is not specified, one and only one of SecretString and SecretBinary must be non-empty. If VersionStage is specified, both can be omitted to only migrate the label, but they cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, both fields must be omitted.</p>
     */
    public void setSecretBinary(String SecretBinary) {
        this.SecretBinary = SecretBinary;
    }

    /**
     * Get <p>New text credential content, which does not need to be Base64-encoded. Only custom credentials support content update through this API.</p><p>Input limits: If VersionStage is not specified, one and only one of SecretString and SecretBinary must be non-empty. If VersionStage is specified, both can be omitted to only migrate the label, but they cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, both fields must be omitted.</p> 
     * @return SecretString <p>New text credential content, which does not need to be Base64-encoded. Only custom credentials support content update through this API.</p><p>Input limits: If VersionStage is not specified, one and only one of SecretString and SecretBinary must be non-empty. If VersionStage is specified, both can be omitted to only migrate the label, but they cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, both fields must be omitted.</p>
     */
    public String getSecretString() {
        return this.SecretString;
    }

    /**
     * Set <p>New text credential content, which does not need to be Base64-encoded. Only custom credentials support content update through this API.</p><p>Input limits: If VersionStage is not specified, one and only one of SecretString and SecretBinary must be non-empty. If VersionStage is specified, both can be omitted to only migrate the label, but they cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, both fields must be omitted.</p>
     * @param SecretString <p>New text credential content, which does not need to be Base64-encoded. Only custom credentials support content update through this API.</p><p>Input limits: If VersionStage is not specified, one and only one of SecretString and SecretBinary must be non-empty. If VersionStage is specified, both can be omitted to only migrate the label, but they cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, both fields must be omitted.</p>
     */
    public void setSecretString(String SecretString) {
        this.SecretString = SecretString;
    }

    /**
     * Get <p>Sets or migrates the Stage_Current label to the existing version specified by VersionId. This parameter is case-sensitive.</p><p>Input limits: This parameter supports custom credentials, cloud product credentials, and Redis/MongoDB credentials. VersionId is required.</p><p>For custom credentials, you can set only the label or update the content at the same time. SecretString and SecretBinary cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, only label operations are supported, and both content fields must be omitted. The label is bound to the version number, and the original rotation process remains unchanged. Binding a historical version does not guarantee that the account and password are still valid.</p> 
     * @return VersionStage <p>Sets or migrates the Stage_Current label to the existing version specified by VersionId. This parameter is case-sensitive.</p><p>Input limits: This parameter supports custom credentials, cloud product credentials, and Redis/MongoDB credentials. VersionId is required.</p><p>For custom credentials, you can set only the label or update the content at the same time. SecretString and SecretBinary cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, only label operations are supported, and both content fields must be omitted. The label is bound to the version number, and the original rotation process remains unchanged. Binding a historical version does not guarantee that the account and password are still valid.</p>
     */
    public String getVersionStage() {
        return this.VersionStage;
    }

    /**
     * Set <p>Sets or migrates the Stage_Current label to the existing version specified by VersionId. This parameter is case-sensitive.</p><p>Input limits: This parameter supports custom credentials, cloud product credentials, and Redis/MongoDB credentials. VersionId is required.</p><p>For custom credentials, you can set only the label or update the content at the same time. SecretString and SecretBinary cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, only label operations are supported, and both content fields must be omitted. The label is bound to the version number, and the original rotation process remains unchanged. Binding a historical version does not guarantee that the account and password are still valid.</p>
     * @param VersionStage <p>Sets or migrates the Stage_Current label to the existing version specified by VersionId. This parameter is case-sensitive.</p><p>Input limits: This parameter supports custom credentials, cloud product credentials, and Redis/MongoDB credentials. VersionId is required.</p><p>For custom credentials, you can set only the label or update the content at the same time. SecretString and SecretBinary cannot be non-empty at the same time. For cloud product credentials and Redis/MongoDB credentials, only label operations are supported, and both content fields must be omitted. The label is bound to the version number, and the original rotation process remains unchanged. Binding a historical version does not guarantee that the account and password are still valid.</p>
     */
    public void setVersionStage(String VersionStage) {
        this.VersionStage = VersionStage;
    }

    public UpdateSecretRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateSecretRequest(UpdateSecretRequest source) {
        if (source.SecretName != null) {
            this.SecretName = new String(source.SecretName);
        }
        if (source.VersionId != null) {
            this.VersionId = new String(source.VersionId);
        }
        if (source.SecretBinary != null) {
            this.SecretBinary = new String(source.SecretBinary);
        }
        if (source.SecretString != null) {
            this.SecretString = new String(source.SecretString);
        }
        if (source.VersionStage != null) {
            this.VersionStage = new String(source.VersionStage);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SecretName", this.SecretName);
        this.setParamSimple(map, prefix + "VersionId", this.VersionId);
        this.setParamSimple(map, prefix + "SecretBinary", this.SecretBinary);
        this.setParamSimple(map, prefix + "SecretString", this.SecretString);
        this.setParamSimple(map, prefix + "VersionStage", this.VersionStage);

    }
}

