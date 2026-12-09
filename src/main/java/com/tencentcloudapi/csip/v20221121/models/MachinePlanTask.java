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

public class MachinePlanTask extends AbstractModel {

    /**
    * <p>Command</p>
    */
    @SerializedName("Command")
    @Expose
    private String Command;

    /**
    * <p>Configuration path</p>
    */
    @SerializedName("ConfigPath")
    @Expose
    private String ConfigPath;

    /**
    * <p>Execution cycle</p>
    */
    @SerializedName("Cycle")
    @Expose
    private String Cycle;

    /**
    * <p>First collection time (Unix timestamp).</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private Long FirstTime;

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
    * <p>Enablement status. Valid values: 0 (disabled), 1 (enabled).</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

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
     * Get <p>Command</p> 
     * @return Command <p>Command</p>
     */
    public String getCommand() {
        return this.Command;
    }

    /**
     * Set <p>Command</p>
     * @param Command <p>Command</p>
     */
    public void setCommand(String Command) {
        this.Command = Command;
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
     * Get <p>Execution cycle</p> 
     * @return Cycle <p>Execution cycle</p>
     */
    public String getCycle() {
        return this.Cycle;
    }

    /**
     * Set <p>Execution cycle</p>
     * @param Cycle <p>Execution cycle</p>
     */
    public void setCycle(String Cycle) {
        this.Cycle = Cycle;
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
     * Get <p>Enablement status. Valid values: 0 (disabled), 1 (enabled).</p> 
     * @return Status <p>Enablement status. Valid values: 0 (disabled), 1 (enabled).</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Enablement status. Valid values: 0 (disabled), 1 (enabled).</p>
     * @param Status <p>Enablement status. Valid values: 0 (disabled), 1 (enabled).</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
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

    public MachinePlanTask() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachinePlanTask(MachinePlanTask source) {
        if (source.Command != null) {
            this.Command = new String(source.Command);
        }
        if (source.ConfigPath != null) {
            this.ConfigPath = new String(source.ConfigPath);
        }
        if (source.Cycle != null) {
            this.Cycle = new String(source.Cycle);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.IsNew != null) {
            this.IsNew = new Long(source.IsNew);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
        if (source.User != null) {
            this.User = new String(source.User);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Command", this.Command);
        this.setParamSimple(map, prefix + "ConfigPath", this.ConfigPath);
        this.setParamSimple(map, prefix + "Cycle", this.Cycle);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "User", this.User);

    }
}

