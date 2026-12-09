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

public class MachineProcess extends AbstractModel {

    /**
    * <p>Process description</p>
    */
    @SerializedName("Desc")
    @Expose
    private String Desc;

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
    * <p>Digital signature. Parameter value: 0 - none, 1 - present</p>
    */
    @SerializedName("HasSign")
    @Expose
    private Long HasSign;

    /**
    * <p>Whether to install via a package. Valid values: 0 (no) and 1 (yes).</p>
    */
    @SerializedName("InstallByPackage")
    @Expose
    private Long InstallByPackage;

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
    * <p>Name.</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>Software package name</p>
    */
    @SerializedName("PackageName")
    @Expose
    private String PackageName;

    /**
    * <p>Startup parameter</p>
    */
    @SerializedName("Param")
    @Expose
    private String Param;

    /**
    * <p>Parent process name</p>
    */
    @SerializedName("ParentProcessName")
    @Expose
    private String ParentProcessName;

    /**
    * <p>Path.</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>Process ID</p>
    */
    @SerializedName("Pid")
    @Expose
    private String Pid;

    /**
    * <p>Parent process PID</p>
    */
    @SerializedName("Ppid")
    @Expose
    private String Ppid;

    /**
    * <p>Startup time (Unix timestamp).</p>
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>TTY</p>
    */
    @SerializedName("Tty")
    @Expose
    private String Tty;

    /**
    * <p>Process status</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Data update time (Unix timestamp)</p>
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
     * Get <p>Process description</p> 
     * @return Desc <p>Process description</p>
     */
    public String getDesc() {
        return this.Desc;
    }

    /**
     * Set <p>Process description</p>
     * @param Desc <p>Process description</p>
     */
    public void setDesc(String Desc) {
        this.Desc = Desc;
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
     * Get <p>Digital signature. Parameter value: 0 - none, 1 - present</p> 
     * @return HasSign <p>Digital signature. Parameter value: 0 - none, 1 - present</p>
     */
    public Long getHasSign() {
        return this.HasSign;
    }

    /**
     * Set <p>Digital signature. Parameter value: 0 - none, 1 - present</p>
     * @param HasSign <p>Digital signature. Parameter value: 0 - none, 1 - present</p>
     */
    public void setHasSign(Long HasSign) {
        this.HasSign = HasSign;
    }

    /**
     * Get <p>Whether to install via a package. Valid values: 0 (no) and 1 (yes).</p> 
     * @return InstallByPackage <p>Whether to install via a package. Valid values: 0 (no) and 1 (yes).</p>
     */
    public Long getInstallByPackage() {
        return this.InstallByPackage;
    }

    /**
     * Set <p>Whether to install via a package. Valid values: 0 (no) and 1 (yes).</p>
     * @param InstallByPackage <p>Whether to install via a package. Valid values: 0 (no) and 1 (yes).</p>
     */
    public void setInstallByPackage(Long InstallByPackage) {
        this.InstallByPackage = InstallByPackage;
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
     * Get <p>Software package name</p> 
     * @return PackageName <p>Software package name</p>
     */
    public String getPackageName() {
        return this.PackageName;
    }

    /**
     * Set <p>Software package name</p>
     * @param PackageName <p>Software package name</p>
     */
    public void setPackageName(String PackageName) {
        this.PackageName = PackageName;
    }

    /**
     * Get <p>Startup parameter</p> 
     * @return Param <p>Startup parameter</p>
     */
    public String getParam() {
        return this.Param;
    }

    /**
     * Set <p>Startup parameter</p>
     * @param Param <p>Startup parameter</p>
     */
    public void setParam(String Param) {
        this.Param = Param;
    }

    /**
     * Get <p>Parent process name</p> 
     * @return ParentProcessName <p>Parent process name</p>
     */
    public String getParentProcessName() {
        return this.ParentProcessName;
    }

    /**
     * Set <p>Parent process name</p>
     * @param ParentProcessName <p>Parent process name</p>
     */
    public void setParentProcessName(String ParentProcessName) {
        this.ParentProcessName = ParentProcessName;
    }

    /**
     * Get <p>Path.</p> 
     * @return Path <p>Path.</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>Path.</p>
     * @param Path <p>Path.</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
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
     * Get <p>Parent process PID</p> 
     * @return Ppid <p>Parent process PID</p>
     */
    public String getPpid() {
        return this.Ppid;
    }

    /**
     * Set <p>Parent process PID</p>
     * @param Ppid <p>Parent process PID</p>
     */
    public void setPpid(String Ppid) {
        this.Ppid = Ppid;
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
     * @return Tty <p>TTY</p>
     */
    public String getTty() {
        return this.Tty;
    }

    /**
     * Set <p>TTY</p>
     * @param Tty <p>TTY</p>
     */
    public void setTty(String Tty) {
        this.Tty = Tty;
    }

    /**
     * Get <p>Process status</p> 
     * @return Type <p>Process status</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Process status</p>
     * @param Type <p>Process status</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Data update time (Unix timestamp)</p> 
     * @return UpdateTime <p>Data update time (Unix timestamp)</p>
     */
    public Long getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>Data update time (Unix timestamp)</p>
     * @param UpdateTime <p>Data update time (Unix timestamp)</p>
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

    public MachineProcess() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachineProcess(MachineProcess source) {
        if (source.Desc != null) {
            this.Desc = new String(source.Desc);
        }
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.GroupName != null) {
            this.GroupName = new String(source.GroupName);
        }
        if (source.HasSign != null) {
            this.HasSign = new Long(source.HasSign);
        }
        if (source.InstallByPackage != null) {
            this.InstallByPackage = new Long(source.InstallByPackage);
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
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.PackageName != null) {
            this.PackageName = new String(source.PackageName);
        }
        if (source.Param != null) {
            this.Param = new String(source.Param);
        }
        if (source.ParentProcessName != null) {
            this.ParentProcessName = new String(source.ParentProcessName);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.Pid != null) {
            this.Pid = new String(source.Pid);
        }
        if (source.Ppid != null) {
            this.Ppid = new String(source.Ppid);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.Tty != null) {
            this.Tty = new String(source.Tty);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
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
        this.setParamSimple(map, prefix + "Desc", this.Desc);
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);
        this.setParamSimple(map, prefix + "HasSign", this.HasSign);
        this.setParamSimple(map, prefix + "InstallByPackage", this.InstallByPackage);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "Md5", this.Md5);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "PackageName", this.PackageName);
        this.setParamSimple(map, prefix + "Param", this.Param);
        this.setParamSimple(map, prefix + "ParentProcessName", this.ParentProcessName);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "Pid", this.Pid);
        this.setParamSimple(map, prefix + "Ppid", this.Ppid);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "Tty", this.Tty);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "User", this.User);
        this.setParamSimple(map, prefix + "Version", this.Version);

    }
}

