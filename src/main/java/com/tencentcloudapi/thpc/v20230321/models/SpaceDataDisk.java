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
package com.tencentcloudapi.thpc.v20230321.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SpaceDataDisk extends AbstractModel {

    /**
    * Data disk type. For restrictions on data disk types, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). Valid values: <br />
<li>
  LOCAL_BASIC: local disk<br />
  <li>
    LOCAL_SSD: local SSD disk<br />
    <li>
      LOCAL_NVME: local NVME disk, which is strongly associated with InstanceType and cannot be specified<br />
      <li>
        LOCAL_PRO: local HDD disk, which is strongly associated with InstanceType and cannot be specified<br />
        <li>
          CLOUD_BASIC: basic cloud disk<br />
          <li>
            CLOUD_PREMIUM: premium cloud disk<br />
            <li>
              CLOUD_SSD: SSD cloud disk<br />
              <li>
                CLOUD_HSSD: enhanced SSD cloud disk<br />
                <li>
                  CLOUD_TSSD: ultra-fast SSD cloud disk<br />
                  <li>
                    CLOUD_BSSD: general-purpose SSD cloud disk<br /><br />Default value: LOCAL_BASIC.<br /><br />This parameter is invalid for the `ResizeInstanceDisk` API.
                  </li>
                </li>
              </li>
            </li>
          </li>
        </li>
      </li>
    </li>
  </li>
</li>
    */
    @SerializedName("DiskType")
    @Expose
    private String DiskType;

    /**
    * Data disk
    */
    @SerializedName("DiskId")
    @Expose
    private String DiskId;

    /**
    * Data disk size, in the unit of GB. The minimum adjustment step is 10 GB. The value range varies by data disk type. For specific limits, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). The default value is 0, indicating that no data disk is purchased. For more limits, see the product documentation.
    */
    @SerializedName("DiskSize")
    @Expose
    private Long DiskSize;

    /**
    * Indicates whether the data disk is terminated along with the instance. Valid values:
<li>TRUE: The data disk is terminated when the instance is terminated. Only postpaid hourly cloud disks are supported.</li>
<li>
  FALSE: The data disk is retained when the instance is terminated.<br />
  Default value: TRUE.<br />
  This parameter is currently only used for the `RunInstances` API.
</li>
    */
    @SerializedName("DeleteWithInstance")
    @Expose
    private Boolean DeleteWithInstance;

    /**
    * Data disk snapshot ID. The size of the selected data disk snapshot must be smaller than the data disk size.
    */
    @SerializedName("SnapshotId")
    @Expose
    private String SnapshotId;

    /**
    * Indicates whether the data disk is encrypted. Valid values:
<li>true: encrypted</li>
<li>
  false: not encrypted<br />
  Default value: false.<br />
  This parameter is currently only used for the `RunInstances` API.
</li>
    */
    @SerializedName("Encrypt")
    @Expose
    private Boolean Encrypt;

    /**
    * ID of the custom CMK, which is a UUID or a string similar to kms-abcd1234. It is used to encrypt cloud disks.

This parameter is currently only used for the `CreateWorkspaces` API.
    */
    @SerializedName("KmsKeyId")
    @Expose
    private String KmsKeyId;

    /**
    * Cloud disk performance, in MB/s.
    */
    @SerializedName("ThroughputPerformance")
    @Expose
    private Long ThroughputPerformance;

    /**
    * Burst performance

Note: This feature is in beta.
    */
    @SerializedName("BurstPerformance")
    @Expose
    private Boolean BurstPerformance;

    /**
     * Get Data disk type. For restrictions on data disk types, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). Valid values: <br />
<li>
  LOCAL_BASIC: local disk<br />
  <li>
    LOCAL_SSD: local SSD disk<br />
    <li>
      LOCAL_NVME: local NVME disk, which is strongly associated with InstanceType and cannot be specified<br />
      <li>
        LOCAL_PRO: local HDD disk, which is strongly associated with InstanceType and cannot be specified<br />
        <li>
          CLOUD_BASIC: basic cloud disk<br />
          <li>
            CLOUD_PREMIUM: premium cloud disk<br />
            <li>
              CLOUD_SSD: SSD cloud disk<br />
              <li>
                CLOUD_HSSD: enhanced SSD cloud disk<br />
                <li>
                  CLOUD_TSSD: ultra-fast SSD cloud disk<br />
                  <li>
                    CLOUD_BSSD: general-purpose SSD cloud disk<br /><br />Default value: LOCAL_BASIC.<br /><br />This parameter is invalid for the `ResizeInstanceDisk` API.
                  </li>
                </li>
              </li>
            </li>
          </li>
        </li>
      </li>
    </li>
  </li>
</li> 
     * @return DiskType Data disk type. For restrictions on data disk types, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). Valid values: <br />
<li>
  LOCAL_BASIC: local disk<br />
  <li>
    LOCAL_SSD: local SSD disk<br />
    <li>
      LOCAL_NVME: local NVME disk, which is strongly associated with InstanceType and cannot be specified<br />
      <li>
        LOCAL_PRO: local HDD disk, which is strongly associated with InstanceType and cannot be specified<br />
        <li>
          CLOUD_BASIC: basic cloud disk<br />
          <li>
            CLOUD_PREMIUM: premium cloud disk<br />
            <li>
              CLOUD_SSD: SSD cloud disk<br />
              <li>
                CLOUD_HSSD: enhanced SSD cloud disk<br />
                <li>
                  CLOUD_TSSD: ultra-fast SSD cloud disk<br />
                  <li>
                    CLOUD_BSSD: general-purpose SSD cloud disk<br /><br />Default value: LOCAL_BASIC.<br /><br />This parameter is invalid for the `ResizeInstanceDisk` API.
                  </li>
                </li>
              </li>
            </li>
          </li>
        </li>
      </li>
    </li>
  </li>
</li>
     */
    public String getDiskType() {
        return this.DiskType;
    }

    /**
     * Set Data disk type. For restrictions on data disk types, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). Valid values: <br />
<li>
  LOCAL_BASIC: local disk<br />
  <li>
    LOCAL_SSD: local SSD disk<br />
    <li>
      LOCAL_NVME: local NVME disk, which is strongly associated with InstanceType and cannot be specified<br />
      <li>
        LOCAL_PRO: local HDD disk, which is strongly associated with InstanceType and cannot be specified<br />
        <li>
          CLOUD_BASIC: basic cloud disk<br />
          <li>
            CLOUD_PREMIUM: premium cloud disk<br />
            <li>
              CLOUD_SSD: SSD cloud disk<br />
              <li>
                CLOUD_HSSD: enhanced SSD cloud disk<br />
                <li>
                  CLOUD_TSSD: ultra-fast SSD cloud disk<br />
                  <li>
                    CLOUD_BSSD: general-purpose SSD cloud disk<br /><br />Default value: LOCAL_BASIC.<br /><br />This parameter is invalid for the `ResizeInstanceDisk` API.
                  </li>
                </li>
              </li>
            </li>
          </li>
        </li>
      </li>
    </li>
  </li>
</li>
     * @param DiskType Data disk type. For restrictions on data disk types, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). Valid values: <br />
<li>
  LOCAL_BASIC: local disk<br />
  <li>
    LOCAL_SSD: local SSD disk<br />
    <li>
      LOCAL_NVME: local NVME disk, which is strongly associated with InstanceType and cannot be specified<br />
      <li>
        LOCAL_PRO: local HDD disk, which is strongly associated with InstanceType and cannot be specified<br />
        <li>
          CLOUD_BASIC: basic cloud disk<br />
          <li>
            CLOUD_PREMIUM: premium cloud disk<br />
            <li>
              CLOUD_SSD: SSD cloud disk<br />
              <li>
                CLOUD_HSSD: enhanced SSD cloud disk<br />
                <li>
                  CLOUD_TSSD: ultra-fast SSD cloud disk<br />
                  <li>
                    CLOUD_BSSD: general-purpose SSD cloud disk<br /><br />Default value: LOCAL_BASIC.<br /><br />This parameter is invalid for the `ResizeInstanceDisk` API.
                  </li>
                </li>
              </li>
            </li>
          </li>
        </li>
      </li>
    </li>
  </li>
</li>
     */
    public void setDiskType(String DiskType) {
        this.DiskType = DiskType;
    }

    /**
     * Get Data disk 
     * @return DiskId Data disk
     */
    public String getDiskId() {
        return this.DiskId;
    }

    /**
     * Set Data disk
     * @param DiskId Data disk
     */
    public void setDiskId(String DiskId) {
        this.DiskId = DiskId;
    }

    /**
     * Get Data disk size, in the unit of GB. The minimum adjustment step is 10 GB. The value range varies by data disk type. For specific limits, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). The default value is 0, indicating that no data disk is purchased. For more limits, see the product documentation. 
     * @return DiskSize Data disk size, in the unit of GB. The minimum adjustment step is 10 GB. The value range varies by data disk type. For specific limits, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). The default value is 0, indicating that no data disk is purchased. For more limits, see the product documentation.
     */
    public Long getDiskSize() {
        return this.DiskSize;
    }

    /**
     * Set Data disk size, in the unit of GB. The minimum adjustment step is 10 GB. The value range varies by data disk type. For specific limits, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). The default value is 0, indicating that no data disk is purchased. For more limits, see the product documentation.
     * @param DiskSize Data disk size, in the unit of GB. The minimum adjustment step is 10 GB. The value range varies by data disk type. For specific limits, see [Storage Overview](https://www.tencentcloud.com/document/product/213/4952?from_cn_redirect=1). The default value is 0, indicating that no data disk is purchased. For more limits, see the product documentation.
     */
    public void setDiskSize(Long DiskSize) {
        this.DiskSize = DiskSize;
    }

    /**
     * Get Indicates whether the data disk is terminated along with the instance. Valid values:
<li>TRUE: The data disk is terminated when the instance is terminated. Only postpaid hourly cloud disks are supported.</li>
<li>
  FALSE: The data disk is retained when the instance is terminated.<br />
  Default value: TRUE.<br />
  This parameter is currently only used for the `RunInstances` API.
</li> 
     * @return DeleteWithInstance Indicates whether the data disk is terminated along with the instance. Valid values:
<li>TRUE: The data disk is terminated when the instance is terminated. Only postpaid hourly cloud disks are supported.</li>
<li>
  FALSE: The data disk is retained when the instance is terminated.<br />
  Default value: TRUE.<br />
  This parameter is currently only used for the `RunInstances` API.
</li>
     */
    public Boolean getDeleteWithInstance() {
        return this.DeleteWithInstance;
    }

    /**
     * Set Indicates whether the data disk is terminated along with the instance. Valid values:
<li>TRUE: The data disk is terminated when the instance is terminated. Only postpaid hourly cloud disks are supported.</li>
<li>
  FALSE: The data disk is retained when the instance is terminated.<br />
  Default value: TRUE.<br />
  This parameter is currently only used for the `RunInstances` API.
</li>
     * @param DeleteWithInstance Indicates whether the data disk is terminated along with the instance. Valid values:
<li>TRUE: The data disk is terminated when the instance is terminated. Only postpaid hourly cloud disks are supported.</li>
<li>
  FALSE: The data disk is retained when the instance is terminated.<br />
  Default value: TRUE.<br />
  This parameter is currently only used for the `RunInstances` API.
</li>
     */
    public void setDeleteWithInstance(Boolean DeleteWithInstance) {
        this.DeleteWithInstance = DeleteWithInstance;
    }

    /**
     * Get Data disk snapshot ID. The size of the selected data disk snapshot must be smaller than the data disk size. 
     * @return SnapshotId Data disk snapshot ID. The size of the selected data disk snapshot must be smaller than the data disk size.
     */
    public String getSnapshotId() {
        return this.SnapshotId;
    }

    /**
     * Set Data disk snapshot ID. The size of the selected data disk snapshot must be smaller than the data disk size.
     * @param SnapshotId Data disk snapshot ID. The size of the selected data disk snapshot must be smaller than the data disk size.
     */
    public void setSnapshotId(String SnapshotId) {
        this.SnapshotId = SnapshotId;
    }

    /**
     * Get Indicates whether the data disk is encrypted. Valid values:
<li>true: encrypted</li>
<li>
  false: not encrypted<br />
  Default value: false.<br />
  This parameter is currently only used for the `RunInstances` API.
</li> 
     * @return Encrypt Indicates whether the data disk is encrypted. Valid values:
<li>true: encrypted</li>
<li>
  false: not encrypted<br />
  Default value: false.<br />
  This parameter is currently only used for the `RunInstances` API.
</li>
     */
    public Boolean getEncrypt() {
        return this.Encrypt;
    }

    /**
     * Set Indicates whether the data disk is encrypted. Valid values:
<li>true: encrypted</li>
<li>
  false: not encrypted<br />
  Default value: false.<br />
  This parameter is currently only used for the `RunInstances` API.
</li>
     * @param Encrypt Indicates whether the data disk is encrypted. Valid values:
<li>true: encrypted</li>
<li>
  false: not encrypted<br />
  Default value: false.<br />
  This parameter is currently only used for the `RunInstances` API.
</li>
     */
    public void setEncrypt(Boolean Encrypt) {
        this.Encrypt = Encrypt;
    }

    /**
     * Get ID of the custom CMK, which is a UUID or a string similar to kms-abcd1234. It is used to encrypt cloud disks.

This parameter is currently only used for the `CreateWorkspaces` API. 
     * @return KmsKeyId ID of the custom CMK, which is a UUID or a string similar to kms-abcd1234. It is used to encrypt cloud disks.

This parameter is currently only used for the `CreateWorkspaces` API.
     */
    public String getKmsKeyId() {
        return this.KmsKeyId;
    }

    /**
     * Set ID of the custom CMK, which is a UUID or a string similar to kms-abcd1234. It is used to encrypt cloud disks.

This parameter is currently only used for the `CreateWorkspaces` API.
     * @param KmsKeyId ID of the custom CMK, which is a UUID or a string similar to kms-abcd1234. It is used to encrypt cloud disks.

This parameter is currently only used for the `CreateWorkspaces` API.
     */
    public void setKmsKeyId(String KmsKeyId) {
        this.KmsKeyId = KmsKeyId;
    }

    /**
     * Get Cloud disk performance, in MB/s. 
     * @return ThroughputPerformance Cloud disk performance, in MB/s.
     */
    public Long getThroughputPerformance() {
        return this.ThroughputPerformance;
    }

    /**
     * Set Cloud disk performance, in MB/s.
     * @param ThroughputPerformance Cloud disk performance, in MB/s.
     */
    public void setThroughputPerformance(Long ThroughputPerformance) {
        this.ThroughputPerformance = ThroughputPerformance;
    }

    /**
     * Get Burst performance

Note: This feature is in beta. 
     * @return BurstPerformance Burst performance

Note: This feature is in beta.
     */
    public Boolean getBurstPerformance() {
        return this.BurstPerformance;
    }

    /**
     * Set Burst performance

Note: This feature is in beta.
     * @param BurstPerformance Burst performance

Note: This feature is in beta.
     */
    public void setBurstPerformance(Boolean BurstPerformance) {
        this.BurstPerformance = BurstPerformance;
    }

    public SpaceDataDisk() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SpaceDataDisk(SpaceDataDisk source) {
        if (source.DiskType != null) {
            this.DiskType = new String(source.DiskType);
        }
        if (source.DiskId != null) {
            this.DiskId = new String(source.DiskId);
        }
        if (source.DiskSize != null) {
            this.DiskSize = new Long(source.DiskSize);
        }
        if (source.DeleteWithInstance != null) {
            this.DeleteWithInstance = new Boolean(source.DeleteWithInstance);
        }
        if (source.SnapshotId != null) {
            this.SnapshotId = new String(source.SnapshotId);
        }
        if (source.Encrypt != null) {
            this.Encrypt = new Boolean(source.Encrypt);
        }
        if (source.KmsKeyId != null) {
            this.KmsKeyId = new String(source.KmsKeyId);
        }
        if (source.ThroughputPerformance != null) {
            this.ThroughputPerformance = new Long(source.ThroughputPerformance);
        }
        if (source.BurstPerformance != null) {
            this.BurstPerformance = new Boolean(source.BurstPerformance);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DiskType", this.DiskType);
        this.setParamSimple(map, prefix + "DiskId", this.DiskId);
        this.setParamSimple(map, prefix + "DiskSize", this.DiskSize);
        this.setParamSimple(map, prefix + "DeleteWithInstance", this.DeleteWithInstance);
        this.setParamSimple(map, prefix + "SnapshotId", this.SnapshotId);
        this.setParamSimple(map, prefix + "Encrypt", this.Encrypt);
        this.setParamSimple(map, prefix + "KmsKeyId", this.KmsKeyId);
        this.setParamSimple(map, prefix + "ThroughputPerformance", this.ThroughputPerformance);
        this.setParamSimple(map, prefix + "BurstPerformance", this.BurstPerformance);

    }
}

