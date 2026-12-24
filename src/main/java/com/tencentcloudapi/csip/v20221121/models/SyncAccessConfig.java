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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SyncAccessConfig extends AbstractModel {

    /**
    * <p>Account AppId.</p>
    */
    @SerializedName("AppId")
    @Expose
    private Long AppId;

    /**
    * <p>Account UIN.</p>
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * <p>Account nickname.</p>
    */
    @SerializedName("NickName")
    @Expose
    private String NickName;

    /**
    * <p>ID of the group member that the account belongs to.</p>
    */
    @SerializedName("MemberId")
    @Expose
    private String MemberId;

    /**
    * <p>Indicates whether log access is configured. It is considered configured if any product is configured.</p>Valid values: 0: Not configured; 1: Configured.
    */
    @SerializedName("IsConfig")
    @Expose
    private Long IsConfig;

    /**
    * <p>Indicates whether there is a topic being created. A change in the retention period is not considered as creation in progress.</p>Valid values: 0: No; 1: Yes.
    */
    @SerializedName("ExistCreating")
    @Expose
    private Long ExistCreating;

    /**
    * <p>Access configuration status by product. The product scope includes products that appear in this result.</p>
    */
    @SerializedName("ProductAccessStatus")
    @Expose
    private ProductAccessStatus [] ProductAccessStatus;

    /**
    * <p>Indicates whether the region is the same as that of the current account. Currently, this parameter always returns true.</p>
    */
    @SerializedName("IsSameRegion")
    @Expose
    private Boolean IsSameRegion;

    /**
    * <p>Version of the log format currently written. If no version is recorded, it is V1.</p>Valid values: V1: Legacy; V2: New.
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * <p>Upgrade phase. If empty, no upgrade is in progress. During the upgrade, the version remains the current write version.</p>Valid values: Empty: No upgrade in progress; PREPARING: Creating resources of the new version; HANDOVER: Switching.
    */
    @SerializedName("MigrationPhase")
    @Expose
    private String MigrationPhase;

    /**
     * Get <p>Account AppId.</p> 
     * @return AppId <p>Account AppId.</p>
     */
    public Long getAppId() {
        return this.AppId;
    }

    /**
     * Set <p>Account AppId.</p>
     * @param AppId <p>Account AppId.</p>
     */
    public void setAppId(Long AppId) {
        this.AppId = AppId;
    }

    /**
     * Get <p>Account UIN.</p> 
     * @return Uin <p>Account UIN.</p>
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set <p>Account UIN.</p>
     * @param Uin <p>Account UIN.</p>
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get <p>Account nickname.</p> 
     * @return NickName <p>Account nickname.</p>
     */
    public String getNickName() {
        return this.NickName;
    }

    /**
     * Set <p>Account nickname.</p>
     * @param NickName <p>Account nickname.</p>
     */
    public void setNickName(String NickName) {
        this.NickName = NickName;
    }

    /**
     * Get <p>ID of the group member that the account belongs to.</p> 
     * @return MemberId <p>ID of the group member that the account belongs to.</p>
     */
    public String getMemberId() {
        return this.MemberId;
    }

    /**
     * Set <p>ID of the group member that the account belongs to.</p>
     * @param MemberId <p>ID of the group member that the account belongs to.</p>
     */
    public void setMemberId(String MemberId) {
        this.MemberId = MemberId;
    }

    /**
     * Get <p>Indicates whether log access is configured. It is considered configured if any product is configured.</p>Valid values: 0: Not configured; 1: Configured. 
     * @return IsConfig <p>Indicates whether log access is configured. It is considered configured if any product is configured.</p>Valid values: 0: Not configured; 1: Configured.
     */
    public Long getIsConfig() {
        return this.IsConfig;
    }

    /**
     * Set <p>Indicates whether log access is configured. It is considered configured if any product is configured.</p>Valid values: 0: Not configured; 1: Configured.
     * @param IsConfig <p>Indicates whether log access is configured. It is considered configured if any product is configured.</p>Valid values: 0: Not configured; 1: Configured.
     */
    public void setIsConfig(Long IsConfig) {
        this.IsConfig = IsConfig;
    }

    /**
     * Get <p>Indicates whether there is a topic being created. A change in the retention period is not considered as creation in progress.</p>Valid values: 0: No; 1: Yes. 
     * @return ExistCreating <p>Indicates whether there is a topic being created. A change in the retention period is not considered as creation in progress.</p>Valid values: 0: No; 1: Yes.
     */
    public Long getExistCreating() {
        return this.ExistCreating;
    }

    /**
     * Set <p>Indicates whether there is a topic being created. A change in the retention period is not considered as creation in progress.</p>Valid values: 0: No; 1: Yes.
     * @param ExistCreating <p>Indicates whether there is a topic being created. A change in the retention period is not considered as creation in progress.</p>Valid values: 0: No; 1: Yes.
     */
    public void setExistCreating(Long ExistCreating) {
        this.ExistCreating = ExistCreating;
    }

    /**
     * Get <p>Access configuration status by product. The product scope includes products that appear in this result.</p> 
     * @return ProductAccessStatus <p>Access configuration status by product. The product scope includes products that appear in this result.</p>
     */
    public ProductAccessStatus [] getProductAccessStatus() {
        return this.ProductAccessStatus;
    }

    /**
     * Set <p>Access configuration status by product. The product scope includes products that appear in this result.</p>
     * @param ProductAccessStatus <p>Access configuration status by product. The product scope includes products that appear in this result.</p>
     */
    public void setProductAccessStatus(ProductAccessStatus [] ProductAccessStatus) {
        this.ProductAccessStatus = ProductAccessStatus;
    }

    /**
     * Get <p>Indicates whether the region is the same as that of the current account. Currently, this parameter always returns true.</p> 
     * @return IsSameRegion <p>Indicates whether the region is the same as that of the current account. Currently, this parameter always returns true.</p>
     */
    public Boolean getIsSameRegion() {
        return this.IsSameRegion;
    }

    /**
     * Set <p>Indicates whether the region is the same as that of the current account. Currently, this parameter always returns true.</p>
     * @param IsSameRegion <p>Indicates whether the region is the same as that of the current account. Currently, this parameter always returns true.</p>
     */
    public void setIsSameRegion(Boolean IsSameRegion) {
        this.IsSameRegion = IsSameRegion;
    }

    /**
     * Get <p>Version of the log format currently written. If no version is recorded, it is V1.</p>Valid values: V1: Legacy; V2: New. 
     * @return Version <p>Version of the log format currently written. If no version is recorded, it is V1.</p>Valid values: V1: Legacy; V2: New.
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set <p>Version of the log format currently written. If no version is recorded, it is V1.</p>Valid values: V1: Legacy; V2: New.
     * @param Version <p>Version of the log format currently written. If no version is recorded, it is V1.</p>Valid values: V1: Legacy; V2: New.
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get <p>Upgrade phase. If empty, no upgrade is in progress. During the upgrade, the version remains the current write version.</p>Valid values: Empty: No upgrade in progress; PREPARING: Creating resources of the new version; HANDOVER: Switching. 
     * @return MigrationPhase <p>Upgrade phase. If empty, no upgrade is in progress. During the upgrade, the version remains the current write version.</p>Valid values: Empty: No upgrade in progress; PREPARING: Creating resources of the new version; HANDOVER: Switching.
     */
    public String getMigrationPhase() {
        return this.MigrationPhase;
    }

    /**
     * Set <p>Upgrade phase. If empty, no upgrade is in progress. During the upgrade, the version remains the current write version.</p>Valid values: Empty: No upgrade in progress; PREPARING: Creating resources of the new version; HANDOVER: Switching.
     * @param MigrationPhase <p>Upgrade phase. If empty, no upgrade is in progress. During the upgrade, the version remains the current write version.</p>Valid values: Empty: No upgrade in progress; PREPARING: Creating resources of the new version; HANDOVER: Switching.
     */
    public void setMigrationPhase(String MigrationPhase) {
        this.MigrationPhase = MigrationPhase;
    }

    public SyncAccessConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SyncAccessConfig(SyncAccessConfig source) {
        if (source.AppId != null) {
            this.AppId = new Long(source.AppId);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.NickName != null) {
            this.NickName = new String(source.NickName);
        }
        if (source.MemberId != null) {
            this.MemberId = new String(source.MemberId);
        }
        if (source.IsConfig != null) {
            this.IsConfig = new Long(source.IsConfig);
        }
        if (source.ExistCreating != null) {
            this.ExistCreating = new Long(source.ExistCreating);
        }
        if (source.ProductAccessStatus != null) {
            this.ProductAccessStatus = new ProductAccessStatus[source.ProductAccessStatus.length];
            for (int i = 0; i < source.ProductAccessStatus.length; i++) {
                this.ProductAccessStatus[i] = new ProductAccessStatus(source.ProductAccessStatus[i]);
            }
        }
        if (source.IsSameRegion != null) {
            this.IsSameRegion = new Boolean(source.IsSameRegion);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.MigrationPhase != null) {
            this.MigrationPhase = new String(source.MigrationPhase);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AppId", this.AppId);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "NickName", this.NickName);
        this.setParamSimple(map, prefix + "MemberId", this.MemberId);
        this.setParamSimple(map, prefix + "IsConfig", this.IsConfig);
        this.setParamSimple(map, prefix + "ExistCreating", this.ExistCreating);
        this.setParamArrayObj(map, prefix + "ProductAccessStatus.", this.ProductAccessStatus);
        this.setParamSimple(map, prefix + "IsSameRegion", this.IsSameRegion);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "MigrationPhase", this.MigrationPhase);

    }
}

