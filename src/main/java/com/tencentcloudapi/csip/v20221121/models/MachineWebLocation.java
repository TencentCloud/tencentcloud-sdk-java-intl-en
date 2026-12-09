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

public class MachineWebLocation extends AbstractModel {

    /**
    * <p>Startup command.</p>
    */
    @SerializedName("Command")
    @Expose
    private String Command;

    /**
    * <p>First collection time (Unix timestamp).</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private Long FirstTime;

    /**
    * <p>IP binding</p>
    */
    @SerializedName("Ip")
    @Expose
    private String Ip;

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
    * <p>Main directory</p>
    */
    @SerializedName("MainPath")
    @Expose
    private String MainPath;

    /**
    * <p>Home directory owner</p>
    */
    @SerializedName("MainPathOwner")
    @Expose
    private String MainPathOwner;

    /**
    * <p>Domain name</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Number of paths</p>
    */
    @SerializedName("PathCount")
    @Expose
    private Long PathCount;

    /**
    * <p>Owner permissions</p>
    */
    @SerializedName("Permission")
    @Expose
    private String Permission;

    /**
    * <p>Port.</p>
    */
    @SerializedName("Port")
    @Expose
    private String Port;

    /**
    * <p>Protocol</p>
    */
    @SerializedName("Proto")
    @Expose
    private String Proto;

    /**
    * <p>Security module status. Value: 0: not enabled; 1: enabled; 999: null (nginx only)</p>
    */
    @SerializedName("SafeStatus")
    @Expose
    private Long SafeStatus;

    /**
    * <p>Service type</p>
    */
    @SerializedName("ServiceType")
    @Expose
    private String ServiceType;

    /**
    * <p>Data update time (Unix timestamp).</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
    * <p>Running user.</p>
    */
    @SerializedName("User")
    @Expose
    private String User;

    /**
    * <p>Web site ID</p>
    */
    @SerializedName("WebId")
    @Expose
    private String WebId;

    /**
     * Get <p>Startup command.</p> 
     * @return Command <p>Startup command.</p>
     */
    public String getCommand() {
        return this.Command;
    }

    /**
     * Set <p>Startup command.</p>
     * @param Command <p>Startup command.</p>
     */
    public void setCommand(String Command) {
        this.Command = Command;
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
     * Get <p>IP binding</p> 
     * @return Ip <p>IP binding</p>
     */
    public String getIp() {
        return this.Ip;
    }

    /**
     * Set <p>IP binding</p>
     * @param Ip <p>IP binding</p>
     */
    public void setIp(String Ip) {
        this.Ip = Ip;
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
     * Get <p>Main directory</p> 
     * @return MainPath <p>Main directory</p>
     */
    public String getMainPath() {
        return this.MainPath;
    }

    /**
     * Set <p>Main directory</p>
     * @param MainPath <p>Main directory</p>
     */
    public void setMainPath(String MainPath) {
        this.MainPath = MainPath;
    }

    /**
     * Get <p>Home directory owner</p> 
     * @return MainPathOwner <p>Home directory owner</p>
     */
    public String getMainPathOwner() {
        return this.MainPathOwner;
    }

    /**
     * Set <p>Home directory owner</p>
     * @param MainPathOwner <p>Home directory owner</p>
     */
    public void setMainPathOwner(String MainPathOwner) {
        this.MainPathOwner = MainPathOwner;
    }

    /**
     * Get <p>Domain name</p> 
     * @return Name <p>Domain name</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>Domain name</p>
     * @param Name <p>Domain name</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>Number of paths</p> 
     * @return PathCount <p>Number of paths</p>
     */
    public Long getPathCount() {
        return this.PathCount;
    }

    /**
     * Set <p>Number of paths</p>
     * @param PathCount <p>Number of paths</p>
     */
    public void setPathCount(Long PathCount) {
        this.PathCount = PathCount;
    }

    /**
     * Get <p>Owner permissions</p> 
     * @return Permission <p>Owner permissions</p>
     */
    public String getPermission() {
        return this.Permission;
    }

    /**
     * Set <p>Owner permissions</p>
     * @param Permission <p>Owner permissions</p>
     */
    public void setPermission(String Permission) {
        this.Permission = Permission;
    }

    /**
     * Get <p>Port.</p> 
     * @return Port <p>Port.</p>
     */
    public String getPort() {
        return this.Port;
    }

    /**
     * Set <p>Port.</p>
     * @param Port <p>Port.</p>
     */
    public void setPort(String Port) {
        this.Port = Port;
    }

    /**
     * Get <p>Protocol</p> 
     * @return Proto <p>Protocol</p>
     */
    public String getProto() {
        return this.Proto;
    }

    /**
     * Set <p>Protocol</p>
     * @param Proto <p>Protocol</p>
     */
    public void setProto(String Proto) {
        this.Proto = Proto;
    }

    /**
     * Get <p>Security module status. Value: 0: not enabled; 1: enabled; 999: null (nginx only)</p> 
     * @return SafeStatus <p>Security module status. Value: 0: not enabled; 1: enabled; 999: null (nginx only)</p>
     */
    public Long getSafeStatus() {
        return this.SafeStatus;
    }

    /**
     * Set <p>Security module status. Value: 0: not enabled; 1: enabled; 999: null (nginx only)</p>
     * @param SafeStatus <p>Security module status. Value: 0: not enabled; 1: enabled; 999: null (nginx only)</p>
     */
    public void setSafeStatus(Long SafeStatus) {
        this.SafeStatus = SafeStatus;
    }

    /**
     * Get <p>Service type</p> 
     * @return ServiceType <p>Service type</p>
     */
    public String getServiceType() {
        return this.ServiceType;
    }

    /**
     * Set <p>Service type</p>
     * @param ServiceType <p>Service type</p>
     */
    public void setServiceType(String ServiceType) {
        this.ServiceType = ServiceType;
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
     * Get <p>Running user.</p> 
     * @return User <p>Running user.</p>
     */
    public String getUser() {
        return this.User;
    }

    /**
     * Set <p>Running user.</p>
     * @param User <p>Running user.</p>
     */
    public void setUser(String User) {
        this.User = User;
    }

    /**
     * Get <p>Web site ID</p> 
     * @return WebId <p>Web site ID</p>
     */
    public String getWebId() {
        return this.WebId;
    }

    /**
     * Set <p>Web site ID</p>
     * @param WebId <p>Web site ID</p>
     */
    public void setWebId(String WebId) {
        this.WebId = WebId;
    }

    public MachineWebLocation() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachineWebLocation(MachineWebLocation source) {
        if (source.Command != null) {
            this.Command = new String(source.Command);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.Ip != null) {
            this.Ip = new String(source.Ip);
        }
        if (source.IsNew != null) {
            this.IsNew = new Long(source.IsNew);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.MainPath != null) {
            this.MainPath = new String(source.MainPath);
        }
        if (source.MainPathOwner != null) {
            this.MainPathOwner = new String(source.MainPathOwner);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.PathCount != null) {
            this.PathCount = new Long(source.PathCount);
        }
        if (source.Permission != null) {
            this.Permission = new String(source.Permission);
        }
        if (source.Port != null) {
            this.Port = new String(source.Port);
        }
        if (source.Proto != null) {
            this.Proto = new String(source.Proto);
        }
        if (source.SafeStatus != null) {
            this.SafeStatus = new Long(source.SafeStatus);
        }
        if (source.ServiceType != null) {
            this.ServiceType = new String(source.ServiceType);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
        if (source.User != null) {
            this.User = new String(source.User);
        }
        if (source.WebId != null) {
            this.WebId = new String(source.WebId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Command", this.Command);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "Ip", this.Ip);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "MainPath", this.MainPath);
        this.setParamSimple(map, prefix + "MainPathOwner", this.MainPathOwner);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "PathCount", this.PathCount);
        this.setParamSimple(map, prefix + "Permission", this.Permission);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "Proto", this.Proto);
        this.setParamSimple(map, prefix + "SafeStatus", this.SafeStatus);
        this.setParamSimple(map, prefix + "ServiceType", this.ServiceType);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "User", this.User);
        this.setParamSimple(map, prefix + "WebId", this.WebId);

    }
}

