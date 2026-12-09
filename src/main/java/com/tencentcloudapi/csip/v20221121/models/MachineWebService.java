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

public class MachineWebService extends AbstractModel {

    /**
    * <p>Binary path</p>
    */
    @SerializedName("BinPath")
    @Expose
    private String BinPath;

    /**
    * <p>Configuration path</p>
    */
    @SerializedName("ConfigPath")
    @Expose
    private String ConfigPath;

    /**
    * <p>First collection time (Unix timestamp).</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private Long FirstTime;

    /**
    * <p>Web service ID</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>Installation path.</p>
    */
    @SerializedName("InstallPath")
    @Expose
    private String InstallPath;

    /**
    * <p>Whether to add</p>
    */
    @SerializedName("IsNew")
    @Expose
    private Long IsNew;

    /**
    * <p>Host basic information</p>
    */
    @SerializedName("MachineInfo")
    @Expose
    private MachineBaseInfo MachineInfo;

    /**
    * <p>Name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Number of associated processes</p>
    */
    @SerializedName("ProcessCount")
    @Expose
    private Long ProcessCount;

    /**
    * <p>Data update time (Unix timestamp).</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
    * <p>User</p>
    */
    @SerializedName("User")
    @Expose
    private String User;

    /**
    * <p>Version.</p>
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
     * Get <p>Binary path</p> 
     * @return BinPath <p>Binary path</p>
     */
    public String getBinPath() {
        return this.BinPath;
    }

    /**
     * Set <p>Binary path</p>
     * @param BinPath <p>Binary path</p>
     */
    public void setBinPath(String BinPath) {
        this.BinPath = BinPath;
    }

    /**
     * Get <p>Configuration path</p> 
     * @return ConfigPath <p>Configuration path</p>
     */
    public String getConfigPath() {
        return this.ConfigPath;
    }

    /**
     * Set <p>Configuration path</p>
     * @param ConfigPath <p>Configuration path</p>
     */
    public void setConfigPath(String ConfigPath) {
        this.ConfigPath = ConfigPath;
    }

    /**
     * Get <p>First collection time (Unix timestamp).</p> 
     * @return FirstTime <p>First collection time (Unix timestamp).</p>
     */
    public Long getFirstTime() {
        return this.FirstTime;
    }

    /**
     * Set <p>First collection time (Unix timestamp).</p>
     * @param FirstTime <p>First collection time (Unix timestamp).</p>
     */
    public void setFirstTime(Long FirstTime) {
        this.FirstTime = FirstTime;
    }

    /**
     * Get <p>Web service ID</p> 
     * @return Id <p>Web service ID</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>Web service ID</p>
     * @param Id <p>Web service ID</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>Installation path.</p> 
     * @return InstallPath <p>Installation path.</p>
     */
    public String getInstallPath() {
        return this.InstallPath;
    }

    /**
     * Set <p>Installation path.</p>
     * @param InstallPath <p>Installation path.</p>
     */
    public void setInstallPath(String InstallPath) {
        this.InstallPath = InstallPath;
    }

    /**
     * Get <p>Whether to add</p> 
     * @return IsNew <p>Whether to add</p>
     */
    public Long getIsNew() {
        return this.IsNew;
    }

    /**
     * Set <p>Whether to add</p>
     * @param IsNew <p>Whether to add</p>
     */
    public void setIsNew(Long IsNew) {
        this.IsNew = IsNew;
    }

    /**
     * Get <p>Host basic information</p> 
     * @return MachineInfo <p>Host basic information</p>
     */
    public MachineBaseInfo getMachineInfo() {
        return this.MachineInfo;
    }

    /**
     * Set <p>Host basic information</p>
     * @param MachineInfo <p>Host basic information</p>
     */
    public void setMachineInfo(MachineBaseInfo MachineInfo) {
        this.MachineInfo = MachineInfo;
    }

    /**
     * Get <p>Name.</p> 
     * @return Name <p>Name.</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Name.</p>
     * @param Name <p>Name.</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Number of associated processes</p> 
     * @return ProcessCount <p>Number of associated processes</p>
     */
    public Long getProcessCount() {
        return this.ProcessCount;
    }

    /**
     * Set <p>Number of associated processes</p>
     * @param ProcessCount <p>Number of associated processes</p>
     */
    public void setProcessCount(Long ProcessCount) {
        this.ProcessCount = ProcessCount;
    }

    /**
     * Get <p>Data update time (Unix timestamp).</p> 
     * @return UpdateTime <p>Data update time (Unix timestamp).</p>
     */
    public Long getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Data update time (Unix timestamp).</p>
     * @param UpdateTime <p>Data update time (Unix timestamp).</p>
     */
    public void setUpdateTime(Long UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>User</p> 
     * @return User <p>User</p>
     */
    public String getUser() {
        return this.User;
    }

    /**
     * Set <p>User</p>
     * @param User <p>User</p>
     */
    public void setUser(String User) {
        this.User = User;
    }

    /**
     * Get <p>Version.</p> 
     * @return Version <p>Version.</p>
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set <p>Version.</p>
     * @param Version <p>Version.</p>
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    public MachineWebService() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachineWebService(MachineWebService source) {
        if (source.BinPath != null) {
            this.BinPath = new String(source.BinPath);
        }
        if (source.ConfigPath != null) {
            this.ConfigPath = new String(source.ConfigPath);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.InstallPath != null) {
            this.InstallPath = new String(source.InstallPath);
        }
        if (source.IsNew != null) {
            this.IsNew = new Long(source.IsNew);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.ProcessCount != null) {
            this.ProcessCount = new Long(source.ProcessCount);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
        if (source.User != null) {
            this.User = new String(source.User);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BinPath", this.BinPath);
        this.setParamSimple(map, prefix + "ConfigPath", this.ConfigPath);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "InstallPath", this.InstallPath);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "ProcessCount", this.ProcessCount);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "User", this.User);
        this.setParamSimple(map, prefix + "Version", this.Version);

    }
}

