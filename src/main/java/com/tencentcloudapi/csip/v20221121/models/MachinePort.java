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

public class MachinePort extends AbstractModel {

    /**
    * <p>IP binding</p>
    */
    @SerializedName("BindIp")
    @Expose
    private String BindIp;

    /**
    * <p>First collection time (Unix timestamp).</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private Long FirstTime;

    /**
    * <p>Associated group</p>
    */
    @SerializedName("GroupName")
    @Expose
    private String GroupName;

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
    * <p>Process MD5</p>
    */
    @SerializedName("Md5")
    @Expose
    private String Md5;

    /**
    * <p>Startup parameters</p>
    */
    @SerializedName("Param")
    @Expose
    private String Param;

    /**
    * <p>Parent process name.</p>
    */
    @SerializedName("ParentProcessName")
    @Expose
    private String ParentProcessName;

    /**
    * <p>Process ID</p>
    */
    @SerializedName("Pid")
    @Expose
    private String Pid;

    /**
    * <p>Port.</p>
    */
    @SerializedName("Port")
    @Expose
    private String Port;

    /**
    * <p>Parent process PID.</p>
    */
    @SerializedName("Ppid")
    @Expose
    private String Ppid;

    /**
    * <p>Process name.</p>
    */
    @SerializedName("ProcessName")
    @Expose
    private String ProcessName;

    /**
    * <p>Process path.</p>
    */
    @SerializedName("ProcessPath")
    @Expose
    private String ProcessPath;

    /**
    * <p>Process version</p>
    */
    @SerializedName("ProcessVersion")
    @Expose
    private String ProcessVersion;

    /**
    * <p>Protocol</p>
    */
    @SerializedName("Proto")
    @Expose
    private String Proto;

    /**
    * <p>Startup time (Unix timestamp).</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>TTY</p>
    */
    @SerializedName("Teletype")
    @Expose
    private String Teletype;

    /**
    * <p>Data update time (Unix timestamp).</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
    * <p>Running user</p>
    */
    @SerializedName("User")
    @Expose
    private String User;

    /**
     * Get <p>IP binding</p> 
     * @return BindIp <p>IP binding</p>
     */
    public String getBindIp() {
        return this.BindIp;
    }

    /**
     * Set <p>IP binding</p>
     * @param BindIp <p>IP binding</p>
     */
    public void setBindIp(String BindIp) {
        this.BindIp = BindIp;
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
     * Get <p>Associated group</p> 
     * @return GroupName <p>Associated group</p>
     */
    public String getGroupName() {
        return this.GroupName;
    }

    /**
     * Set <p>Associated group</p>
     * @param GroupName <p>Associated group</p>
     */
    public void setGroupName(String GroupName) {
        this.GroupName = GroupName;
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
     * Get <p>Process MD5</p> 
     * @return Md5 <p>Process MD5</p>
     */
    public String getMd5() {
        return this.Md5;
    }

    /**
     * Set <p>Process MD5</p>
     * @param Md5 <p>Process MD5</p>
     */
    public void setMd5(String Md5) {
        this.Md5 = Md5;
    }

    /**
     * Get <p>Startup parameters</p> 
     * @return Param <p>Startup parameters</p>
     */
    public String getParam() {
        return this.Param;
    }

    /**
     * Set <p>Startup parameters</p>
     * @param Param <p>Startup parameters</p>
     */
    public void setParam(String Param) {
        this.Param = Param;
    }

    /**
     * Get <p>Parent process name.</p> 
     * @return ParentProcessName <p>Parent process name.</p>
     */
    public String getParentProcessName() {
        return this.ParentProcessName;
    }

    /**
     * Set <p>Parent process name.</p>
     * @param ParentProcessName <p>Parent process name.</p>
     */
    public void setParentProcessName(String ParentProcessName) {
        this.ParentProcessName = ParentProcessName;
    }

    /**
     * Get <p>Process ID</p> 
     * @return Pid <p>Process ID</p>
     */
    public String getPid() {
        return this.Pid;
    }

    /**
     * Set <p>Process ID</p>
     * @param Pid <p>Process ID</p>
     */
    public void setPid(String Pid) {
        this.Pid = Pid;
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
     * Get <p>Parent process PID.</p> 
     * @return Ppid <p>Parent process PID.</p>
     */
    public String getPpid() {
        return this.Ppid;
    }

    /**
     * Set <p>Parent process PID.</p>
     * @param Ppid <p>Parent process PID.</p>
     */
    public void setPpid(String Ppid) {
        this.Ppid = Ppid;
    }

    /**
     * Get <p>Process name.</p> 
     * @return ProcessName <p>Process name.</p>
     */
    public String getProcessName() {
        return this.ProcessName;
    }

    /**
     * Set <p>Process name.</p>
     * @param ProcessName <p>Process name.</p>
     */
    public void setProcessName(String ProcessName) {
        this.ProcessName = ProcessName;
    }

    /**
     * Get <p>Process path.</p> 
     * @return ProcessPath <p>Process path.</p>
     */
    public String getProcessPath() {
        return this.ProcessPath;
    }

    /**
     * Set <p>Process path.</p>
     * @param ProcessPath <p>Process path.</p>
     */
    public void setProcessPath(String ProcessPath) {
        this.ProcessPath = ProcessPath;
    }

    /**
     * Get <p>Process version</p> 
     * @return ProcessVersion <p>Process version</p>
     */
    public String getProcessVersion() {
        return this.ProcessVersion;
    }

    /**
     * Set <p>Process version</p>
     * @param ProcessVersion <p>Process version</p>
     */
    public void setProcessVersion(String ProcessVersion) {
        this.ProcessVersion = ProcessVersion;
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
     * Get <p>Startup time (Unix timestamp).</p> 
     * @return StartTime <p>Startup time (Unix timestamp).</p>
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>Startup time (Unix timestamp).</p>
     * @param StartTime <p>Startup time (Unix timestamp).</p>
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>TTY</p> 
     * @return Teletype <p>TTY</p>
     */
    public String getTeletype() {
        return this.Teletype;
    }

    /**
     * Set <p>TTY</p>
     * @param Teletype <p>TTY</p>
     */
    public void setTeletype(String Teletype) {
        this.Teletype = Teletype;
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
     * Get <p>Running user</p> 
     * @return User <p>Running user</p>
     */
    public String getUser() {
        return this.User;
    }

    /**
     * Set <p>Running user</p>
     * @param User <p>Running user</p>
     */
    public void setUser(String User) {
        this.User = User;
    }

    public MachinePort() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachinePort(MachinePort source) {
        if (source.BindIp != null) {
            this.BindIp = new String(source.BindIp);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.GroupName != null) {
            this.GroupName = new String(source.GroupName);
        }
        if (source.IsNew != null) {
            this.IsNew = new Long(source.IsNew);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.Md5 != null) {
            this.Md5 = new String(source.Md5);
        }
        if (source.Param != null) {
            this.Param = new String(source.Param);
        }
        if (source.ParentProcessName != null) {
            this.ParentProcessName = new String(source.ParentProcessName);
        }
        if (source.Pid != null) {
            this.Pid = new String(source.Pid);
        }
        if (source.Port != null) {
            this.Port = new String(source.Port);
        }
        if (source.Ppid != null) {
            this.Ppid = new String(source.Ppid);
        }
        if (source.ProcessName != null) {
            this.ProcessName = new String(source.ProcessName);
        }
        if (source.ProcessPath != null) {
            this.ProcessPath = new String(source.ProcessPath);
        }
        if (source.ProcessVersion != null) {
            this.ProcessVersion = new String(source.ProcessVersion);
        }
        if (source.Proto != null) {
            this.Proto = new String(source.Proto);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.Teletype != null) {
            this.Teletype = new String(source.Teletype);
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
        this.setParamSimple(map, prefix + "BindIp", this.BindIp);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "Md5", this.Md5);
        this.setParamSimple(map, prefix + "Param", this.Param);
        this.setParamSimple(map, prefix + "ParentProcessName", this.ParentProcessName);
        this.setParamSimple(map, prefix + "Pid", this.Pid);
        this.setParamSimple(map, prefix + "Port", this.Port);
        this.setParamSimple(map, prefix + "Ppid", this.Ppid);
        this.setParamSimple(map, prefix + "ProcessName", this.ProcessName);
        this.setParamSimple(map, prefix + "ProcessPath", this.ProcessPath);
        this.setParamSimple(map, prefix + "ProcessVersion", this.ProcessVersion);
        this.setParamSimple(map, prefix + "Proto", this.Proto);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "Teletype", this.Teletype);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "User", this.User);

    }
}

