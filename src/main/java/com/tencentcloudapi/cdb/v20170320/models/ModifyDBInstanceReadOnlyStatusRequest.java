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
package com.tencentcloudapi.cdb.v20170320.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyDBInstanceReadOnlyStatusRequest extends AbstractModel {

    /**
    * <p>Instance ID in the format of cdb-c1nl9rpv. It is the same as the instance ID displayed in the cloud database console. You can use the <a href="https://www.tencentcloud.com/document/api/236/15872?from_cn_redirect=1">DescribeDBInstances</a> API to query the instance ID, whose value is the `InstanceId` field in the output parameters. This API does not support setting cloud disk edition instances to read-only.</p>
    */
    @SerializedName("InstanceId")
    @Expose
    private String InstanceId;

    /**
    * <p>Whether to set the instance to read-only. Valid values: 1 (set the instance to read-only) and 0 (cancel the read-only state).</p>
    */
    @SerializedName("ReadOnly")
    @Expose
    private Long ReadOnly;

    /**
     * Get <p>Instance ID in the format of cdb-c1nl9rpv. It is the same as the instance ID displayed in the cloud database console. You can use the <a href="https://www.tencentcloud.com/document/api/236/15872?from_cn_redirect=1">DescribeDBInstances</a> API to query the instance ID, whose value is the `InstanceId` field in the output parameters. This API does not support setting cloud disk edition instances to read-only.</p> 
     * @return InstanceId <p>Instance ID in the format of cdb-c1nl9rpv. It is the same as the instance ID displayed in the cloud database console. You can use the <a href="https://www.tencentcloud.com/document/api/236/15872?from_cn_redirect=1">DescribeDBInstances</a> API to query the instance ID, whose value is the `InstanceId` field in the output parameters. This API does not support setting cloud disk edition instances to read-only.</p>
     */
    public String getInstanceId() {
        return this.InstanceId;
    }

    /**
     * Set <p>Instance ID in the format of cdb-c1nl9rpv. It is the same as the instance ID displayed in the cloud database console. You can use the <a href="https://www.tencentcloud.com/document/api/236/15872?from_cn_redirect=1">DescribeDBInstances</a> API to query the instance ID, whose value is the `InstanceId` field in the output parameters. This API does not support setting cloud disk edition instances to read-only.</p>
     * @param InstanceId <p>Instance ID in the format of cdb-c1nl9rpv. It is the same as the instance ID displayed in the cloud database console. You can use the <a href="https://www.tencentcloud.com/document/api/236/15872?from_cn_redirect=1">DescribeDBInstances</a> API to query the instance ID, whose value is the `InstanceId` field in the output parameters. This API does not support setting cloud disk edition instances to read-only.</p>
     */
    public void setInstanceId(String InstanceId) {
        this.InstanceId = InstanceId;
    }

    /**
     * Get <p>Whether to set the instance to read-only. Valid values: 1 (set the instance to read-only) and 0 (cancel the read-only state).</p> 
     * @return ReadOnly <p>Whether to set the instance to read-only. Valid values: 1 (set the instance to read-only) and 0 (cancel the read-only state).</p>
     */
    public Long getReadOnly() {
        return this.ReadOnly;
    }

    /**
     * Set <p>Whether to set the instance to read-only. Valid values: 1 (set the instance to read-only) and 0 (cancel the read-only state).</p>
     * @param ReadOnly <p>Whether to set the instance to read-only. Valid values: 1 (set the instance to read-only) and 0 (cancel the read-only state).</p>
     */
    public void setReadOnly(Long ReadOnly) {
        this.ReadOnly = ReadOnly;
    }

    public ModifyDBInstanceReadOnlyStatusRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyDBInstanceReadOnlyStatusRequest(ModifyDBInstanceReadOnlyStatusRequest source) {
        if (source.InstanceId != null) {
            this.InstanceId = new String(source.InstanceId);
        }
        if (source.ReadOnly != null) {
            this.ReadOnly = new Long(source.ReadOnly);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InstanceId", this.InstanceId);
        this.setParamSimple(map, prefix + "ReadOnly", this.ReadOnly);

    }
}

