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
package com.tencentcloudapi.cfs.v20190719.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyFileSystemAutoScaleUpRuleRequest extends AbstractModel {

    /**
    * File system ID, which can be obtained through [DescribeCfsFileSystems](https://www.tencentcloud.com/document/product/582/38170?from_cn_redirect=1).
    */
    @SerializedName("FileSystemId")
    @Expose
    private String FileSystemId;

    /**
    * Scale-up threshold. The valid range is 10–90.
    */
    @SerializedName("ScaleUpThreshold")
    @Expose
    private Long ScaleUpThreshold;

    /**
    * Target threshold after scale-up. The valid range is 10–90, and this value must be smaller than `ScaleUpThreshold`.
    */
    @SerializedName("TargetThreshold")
    @Expose
    private Long TargetThreshold;

    /**
    * Rule status. 0: Disabled; 1: Enabled. If this parameter is not passed, the original status is retained.
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
     * Get File system ID, which can be obtained through [DescribeCfsFileSystems](https://www.tencentcloud.com/document/product/582/38170?from_cn_redirect=1). 
     * @return FileSystemId File system ID, which can be obtained through [DescribeCfsFileSystems](https://www.tencentcloud.com/document/product/582/38170?from_cn_redirect=1).
     */
    public String getFileSystemId() {
        return this.FileSystemId;
    }

    /**
     * Set File system ID, which can be obtained through [DescribeCfsFileSystems](https://www.tencentcloud.com/document/product/582/38170?from_cn_redirect=1).
     * @param FileSystemId File system ID, which can be obtained through [DescribeCfsFileSystems](https://www.tencentcloud.com/document/product/582/38170?from_cn_redirect=1).
     */
    public void setFileSystemId(String FileSystemId) {
        this.FileSystemId = FileSystemId;
    }

    /**
     * Get Scale-up threshold. The valid range is 10–90. 
     * @return ScaleUpThreshold Scale-up threshold. The valid range is 10–90.
     */
    public Long getScaleUpThreshold() {
        return this.ScaleUpThreshold;
    }

    /**
     * Set Scale-up threshold. The valid range is 10–90.
     * @param ScaleUpThreshold Scale-up threshold. The valid range is 10–90.
     */
    public void setScaleUpThreshold(Long ScaleUpThreshold) {
        this.ScaleUpThreshold = ScaleUpThreshold;
    }

    /**
     * Get Target threshold after scale-up. The valid range is 10–90, and this value must be smaller than `ScaleUpThreshold`. 
     * @return TargetThreshold Target threshold after scale-up. The valid range is 10–90, and this value must be smaller than `ScaleUpThreshold`.
     */
    public Long getTargetThreshold() {
        return this.TargetThreshold;
    }

    /**
     * Set Target threshold after scale-up. The valid range is 10–90, and this value must be smaller than `ScaleUpThreshold`.
     * @param TargetThreshold Target threshold after scale-up. The valid range is 10–90, and this value must be smaller than `ScaleUpThreshold`.
     */
    public void setTargetThreshold(Long TargetThreshold) {
        this.TargetThreshold = TargetThreshold;
    }

    /**
     * Get Rule status. 0: Disabled; 1: Enabled. If this parameter is not passed, the original status is retained. 
     * @return Status Rule status. 0: Disabled; 1: Enabled. If this parameter is not passed, the original status is retained.
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set Rule status. 0: Disabled; 1: Enabled. If this parameter is not passed, the original status is retained.
     * @param Status Rule status. 0: Disabled; 1: Enabled. If this parameter is not passed, the original status is retained.
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    public ModifyFileSystemAutoScaleUpRuleRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyFileSystemAutoScaleUpRuleRequest(ModifyFileSystemAutoScaleUpRuleRequest source) {
        if (source.FileSystemId != null) {
            this.FileSystemId = new String(source.FileSystemId);
        }
        if (source.ScaleUpThreshold != null) {
            this.ScaleUpThreshold = new Long(source.ScaleUpThreshold);
        }
        if (source.TargetThreshold != null) {
            this.TargetThreshold = new Long(source.TargetThreshold);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FileSystemId", this.FileSystemId);
        this.setParamSimple(map, prefix + "ScaleUpThreshold", this.ScaleUpThreshold);
        this.setParamSimple(map, prefix + "TargetThreshold", this.TargetThreshold);
        this.setParamSimple(map, prefix + "Status", this.Status);

    }
}

