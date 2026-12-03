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

public class ModifyDataFlowRequest extends AbstractModel {

    /**
    * Data flow management ID, obtained through the data flow query API.
    */
    @SerializedName("DataFlowId")
    @Expose
    private String DataFlowId;

    /**
    * File system ID, which can be obtained through [DescribeCfsFileSystems](https://www.tencentcloud.com/document/product/582/38170?from_cn_redirect=1).
    */
    @SerializedName("FileSystemId")
    @Expose
    private String FileSystemId;

    /**
    * Data flow name. It supports up to 64 characters and can include Chinese characters, digits, underscores (_), and hyphens (-).
    */
    @SerializedName("DataFlowName")
    @Expose
    private String DataFlowName;

    /**
    * Secret ID.
    */
    @SerializedName("SecretId")
    @Expose
    private String SecretId;

    /**
    * Secret key.
    */
    @SerializedName("SecretKey")
    @Expose
    private String SecretKey;

    /**
    * Topic Parameter used by KafkaConsumer during consumption
    */
    @SerializedName("UserKafkaTopic")
    @Expose
    private String UserKafkaTopic;

    /**
    * Service address
    */
    @SerializedName("ServerAddr")
    @Expose
    private String ServerAddr;

    /**
    * name
    */
    @SerializedName("UserName")
    @Expose
    private String UserName;

    /**
    * Kafka consumer password
    */
    @SerializedName("Password")
    @Expose
    private String Password;

    /**
    * Metadata incremental update switch. 1: Enable; 0: Disable.
    */
    @SerializedName("AutoRefresh")
    @Expose
    private Long AutoRefresh;

    /**
     * Get Data flow management ID, obtained through the data flow query API. 
     * @return DataFlowId Data flow management ID, obtained through the data flow query API.
     */
    public String getDataFlowId() {
        return this.DataFlowId;
    }

    /**
     * Set Data flow management ID, obtained through the data flow query API.
     * @param DataFlowId Data flow management ID, obtained through the data flow query API.
     */
    public void setDataFlowId(String DataFlowId) {
        this.DataFlowId = DataFlowId;
    }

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
     * Get Data flow name. It supports up to 64 characters and can include Chinese characters, digits, underscores (_), and hyphens (-). 
     * @return DataFlowName Data flow name. It supports up to 64 characters and can include Chinese characters, digits, underscores (_), and hyphens (-).
     */
    public String getDataFlowName() {
        return this.DataFlowName;
    }

    /**
     * Set Data flow name. It supports up to 64 characters and can include Chinese characters, digits, underscores (_), and hyphens (-).
     * @param DataFlowName Data flow name. It supports up to 64 characters and can include Chinese characters, digits, underscores (_), and hyphens (-).
     */
    public void setDataFlowName(String DataFlowName) {
        this.DataFlowName = DataFlowName;
    }

    /**
     * Get Secret ID. 
     * @return SecretId Secret ID.
     */
    public String getSecretId() {
        return this.SecretId;
    }

    /**
     * Set Secret ID.
     * @param SecretId Secret ID.
     */
    public void setSecretId(String SecretId) {
        this.SecretId = SecretId;
    }

    /**
     * Get Secret key. 
     * @return SecretKey Secret key.
     */
    public String getSecretKey() {
        return this.SecretKey;
    }

    /**
     * Set Secret key.
     * @param SecretKey Secret key.
     */
    public void setSecretKey(String SecretKey) {
        this.SecretKey = SecretKey;
    }

    /**
     * Get Topic Parameter used by KafkaConsumer during consumption 
     * @return UserKafkaTopic Topic Parameter used by KafkaConsumer during consumption
     */
    public String getUserKafkaTopic() {
        return this.UserKafkaTopic;
    }

    /**
     * Set Topic Parameter used by KafkaConsumer during consumption
     * @param UserKafkaTopic Topic Parameter used by KafkaConsumer during consumption
     */
    public void setUserKafkaTopic(String UserKafkaTopic) {
        this.UserKafkaTopic = UserKafkaTopic;
    }

    /**
     * Get Service address 
     * @return ServerAddr Service address
     */
    public String getServerAddr() {
        return this.ServerAddr;
    }

    /**
     * Set Service address
     * @param ServerAddr Service address
     */
    public void setServerAddr(String ServerAddr) {
        this.ServerAddr = ServerAddr;
    }

    /**
     * Get name 
     * @return UserName name
     */
    public String getUserName() {
        return this.UserName;
    }

    /**
     * Set name
     * @param UserName name
     */
    public void setUserName(String UserName) {
        this.UserName = UserName;
    }

    /**
     * Get Kafka consumer password 
     * @return Password Kafka consumer password
     */
    public String getPassword() {
        return this.Password;
    }

    /**
     * Set Kafka consumer password
     * @param Password Kafka consumer password
     */
    public void setPassword(String Password) {
        this.Password = Password;
    }

    /**
     * Get Metadata incremental update switch. 1: Enable; 0: Disable. 
     * @return AutoRefresh Metadata incremental update switch. 1: Enable; 0: Disable.
     */
    public Long getAutoRefresh() {
        return this.AutoRefresh;
    }

    /**
     * Set Metadata incremental update switch. 1: Enable; 0: Disable.
     * @param AutoRefresh Metadata incremental update switch. 1: Enable; 0: Disable.
     */
    public void setAutoRefresh(Long AutoRefresh) {
        this.AutoRefresh = AutoRefresh;
    }

    public ModifyDataFlowRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyDataFlowRequest(ModifyDataFlowRequest source) {
        if (source.DataFlowId != null) {
            this.DataFlowId = new String(source.DataFlowId);
        }
        if (source.FileSystemId != null) {
            this.FileSystemId = new String(source.FileSystemId);
        }
        if (source.DataFlowName != null) {
            this.DataFlowName = new String(source.DataFlowName);
        }
        if (source.SecretId != null) {
            this.SecretId = new String(source.SecretId);
        }
        if (source.SecretKey != null) {
            this.SecretKey = new String(source.SecretKey);
        }
        if (source.UserKafkaTopic != null) {
            this.UserKafkaTopic = new String(source.UserKafkaTopic);
        }
        if (source.ServerAddr != null) {
            this.ServerAddr = new String(source.ServerAddr);
        }
        if (source.UserName != null) {
            this.UserName = new String(source.UserName);
        }
        if (source.Password != null) {
            this.Password = new String(source.Password);
        }
        if (source.AutoRefresh != null) {
            this.AutoRefresh = new Long(source.AutoRefresh);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DataFlowId", this.DataFlowId);
        this.setParamSimple(map, prefix + "FileSystemId", this.FileSystemId);
        this.setParamSimple(map, prefix + "DataFlowName", this.DataFlowName);
        this.setParamSimple(map, prefix + "SecretId", this.SecretId);
        this.setParamSimple(map, prefix + "SecretKey", this.SecretKey);
        this.setParamSimple(map, prefix + "UserKafkaTopic", this.UserKafkaTopic);
        this.setParamSimple(map, prefix + "ServerAddr", this.ServerAddr);
        this.setParamSimple(map, prefix + "UserName", this.UserName);
        this.setParamSimple(map, prefix + "Password", this.Password);
        this.setParamSimple(map, prefix + "AutoRefresh", this.AutoRefresh);

    }
}

