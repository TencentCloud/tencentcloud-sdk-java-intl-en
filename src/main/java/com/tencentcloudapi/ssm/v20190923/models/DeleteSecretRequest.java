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

public class DeleteSecretRequest extends AbstractModel {

    /**
    * <p>Specifies the name of the credential to delete.</p>
    */
    @SerializedName("SecretName")
    @Expose
    private String SecretName;

    /**
    * <p>Specifies the scheduled deletion date, in days. 0 (default) indicates immediate deletion, and 1-30 indicates the number of days to retain before permanent deletion.<br>When the credential type is SSH key pair credential, this field can only be set to 0.</p>
    */
    @SerializedName("RecoveryWindowInDays")
    @Expose
    private Long RecoveryWindowInDays;

    /**
    * <p>This field is valid when the credential type is SSH key pair credential. Valid values:<br>True -- Cleans up not only the SSH key information stored in this credential, but also the SSH key pair on the CVM side. Note that if the SSH key is bound to a CVM instance at this time, the cleanup will fail.<br>False -- Cleans up only the SSH key information stored in this credential, and does not clean up on the CVM side.</p>
    */
    @SerializedName("CleanSSHKey")
    @Expose
    private Boolean CleanSSHKey;

    /**
    * <p>Deletion mode</p><p>Valid values:</p><ul><li>0: Deletes only the credential.</li><li>1: Deletes both the credential and the account.</li></ul>
    */
    @SerializedName("DeleteMode")
    @Expose
    private Long DeleteMode;

    /**
     * Get <p>Specifies the name of the credential to delete.</p> 
     * @return SecretName <p>Specifies the name of the credential to delete.</p>
     */
    public String getSecretName() {
        return this.SecretName;
    }

    /**
     * Set <p>Specifies the name of the credential to delete.</p>
     * @param SecretName <p>Specifies the name of the credential to delete.</p>
     */
    public void setSecretName(String SecretName) {
        this.SecretName = SecretName;
    }

    /**
     * Get <p>Specifies the scheduled deletion date, in days. 0 (default) indicates immediate deletion, and 1-30 indicates the number of days to retain before permanent deletion.<br>When the credential type is SSH key pair credential, this field can only be set to 0.</p> 
     * @return RecoveryWindowInDays <p>Specifies the scheduled deletion date, in days. 0 (default) indicates immediate deletion, and 1-30 indicates the number of days to retain before permanent deletion.<br>When the credential type is SSH key pair credential, this field can only be set to 0.</p>
     */
    public Long getRecoveryWindowInDays() {
        return this.RecoveryWindowInDays;
    }

    /**
     * Set <p>Specifies the scheduled deletion date, in days. 0 (default) indicates immediate deletion, and 1-30 indicates the number of days to retain before permanent deletion.<br>When the credential type is SSH key pair credential, this field can only be set to 0.</p>
     * @param RecoveryWindowInDays <p>Specifies the scheduled deletion date, in days. 0 (default) indicates immediate deletion, and 1-30 indicates the number of days to retain before permanent deletion.<br>When the credential type is SSH key pair credential, this field can only be set to 0.</p>
     */
    public void setRecoveryWindowInDays(Long RecoveryWindowInDays) {
        this.RecoveryWindowInDays = RecoveryWindowInDays;
    }

    /**
     * Get <p>This field is valid when the credential type is SSH key pair credential. Valid values:<br>True -- Cleans up not only the SSH key information stored in this credential, but also the SSH key pair on the CVM side. Note that if the SSH key is bound to a CVM instance at this time, the cleanup will fail.<br>False -- Cleans up only the SSH key information stored in this credential, and does not clean up on the CVM side.</p> 
     * @return CleanSSHKey <p>This field is valid when the credential type is SSH key pair credential. Valid values:<br>True -- Cleans up not only the SSH key information stored in this credential, but also the SSH key pair on the CVM side. Note that if the SSH key is bound to a CVM instance at this time, the cleanup will fail.<br>False -- Cleans up only the SSH key information stored in this credential, and does not clean up on the CVM side.</p>
     */
    public Boolean getCleanSSHKey() {
        return this.CleanSSHKey;
    }

    /**
     * Set <p>This field is valid when the credential type is SSH key pair credential. Valid values:<br>True -- Cleans up not only the SSH key information stored in this credential, but also the SSH key pair on the CVM side. Note that if the SSH key is bound to a CVM instance at this time, the cleanup will fail.<br>False -- Cleans up only the SSH key information stored in this credential, and does not clean up on the CVM side.</p>
     * @param CleanSSHKey <p>This field is valid when the credential type is SSH key pair credential. Valid values:<br>True -- Cleans up not only the SSH key information stored in this credential, but also the SSH key pair on the CVM side. Note that if the SSH key is bound to a CVM instance at this time, the cleanup will fail.<br>False -- Cleans up only the SSH key information stored in this credential, and does not clean up on the CVM side.</p>
     */
    public void setCleanSSHKey(Boolean CleanSSHKey) {
        this.CleanSSHKey = CleanSSHKey;
    }

    /**
     * Get <p>Deletion mode</p><p>Valid values:</p><ul><li>0: Deletes only the credential.</li><li>1: Deletes both the credential and the account.</li></ul> 
     * @return DeleteMode <p>Deletion mode</p><p>Valid values:</p><ul><li>0: Deletes only the credential.</li><li>1: Deletes both the credential and the account.</li></ul>
     */
    public Long getDeleteMode() {
        return this.DeleteMode;
    }

    /**
     * Set <p>Deletion mode</p><p>Valid values:</p><ul><li>0: Deletes only the credential.</li><li>1: Deletes both the credential and the account.</li></ul>
     * @param DeleteMode <p>Deletion mode</p><p>Valid values:</p><ul><li>0: Deletes only the credential.</li><li>1: Deletes both the credential and the account.</li></ul>
     */
    public void setDeleteMode(Long DeleteMode) {
        this.DeleteMode = DeleteMode;
    }

    public DeleteSecretRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DeleteSecretRequest(DeleteSecretRequest source) {
        if (source.SecretName != null) {
            this.SecretName = new String(source.SecretName);
        }
        if (source.RecoveryWindowInDays != null) {
            this.RecoveryWindowInDays = new Long(source.RecoveryWindowInDays);
        }
        if (source.CleanSSHKey != null) {
            this.CleanSSHKey = new Boolean(source.CleanSSHKey);
        }
        if (source.DeleteMode != null) {
            this.DeleteMode = new Long(source.DeleteMode);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SecretName", this.SecretName);
        this.setParamSimple(map, prefix + "RecoveryWindowInDays", this.RecoveryWindowInDays);
        this.setParamSimple(map, prefix + "CleanSSHKey", this.CleanSSHKey);
        this.setParamSimple(map, prefix + "DeleteMode", this.DeleteMode);

    }
}

