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

public class MachineUser extends AbstractModel {

    /**
    * <p>First collection time (Unix timestamp).</p>
    */
    @SerializedName("FirstTime")
    @Expose
    private Long FirstTime;

    /**
    * <p>GID</p>
    */
    @SerializedName("Gid")
    @Expose
    private String Gid;

    /**
    * <p>Home Directory</p>
    */
    @SerializedName("HomePath")
    @Expose
    private String HomePath;

    /**
    * <p>Whether it is a domain account</p>
    */
    @SerializedName("IsDomain")
    @Expose
    private Long IsDomain;

    /**
    * <p>Whether to add</p>
    */
    @SerializedName("IsNew")
    @Expose
    private Long IsNew;

    /**
    * <p>Whether it is root</p>
    */
    @SerializedName("IsRoot")
    @Expose
    private Long IsRoot;

    /**
    * <p>Whether SSH remote login is allowed</p>
    */
    @SerializedName("IsSshLogin")
    @Expose
    private Long IsSshLogin;

    /**
    * <p>Whether there is sudo permission.</p>
    */
    @SerializedName("IsSudo")
    @Expose
    private Long IsSudo;

    /**
    * <p>Latest login time (Unix timestamp).</p>
    */
    @SerializedName("LastLoginTime")
    @Expose
    private Long LastLoginTime;

    /**
    * <p>Login method.</p>
    */
    @SerializedName("LoginType")
    @Expose
    private String LoginType;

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
    * <p>Password modification time.</p>
    */
    @SerializedName("PasswordChangeTime")
    @Expose
    private String PasswordChangeTime;

    /**
    * <p>Password expiration time.</p>
    */
    @SerializedName("PasswordDueTime")
    @Expose
    private String PasswordDueTime;

    /**
    * <p>Password lockout time (days).</p>
    */
    @SerializedName("PasswordLockDays")
    @Expose
    private Long PasswordLockDays;

    /**
    * <p>Password status</p>
    */
    @SerializedName("PasswordStatus")
    @Expose
    private Long PasswordStatus;

    /**
    * <p>Default shell path</p>
    */
    @SerializedName("Shell")
    @Expose
    private String Shell;

    /**
    * <p>shell logon capability</p>
    */
    @SerializedName("ShellLoginStatus")
    @Expose
    private Long ShellLoginStatus;

    /**
    * <p>Status.</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>UID</p>
    */
    @SerializedName("Uid")
    @Expose
    private String Uid;

    /**
    * <p>Data update time (Unix timestamp).</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private Long UpdateTime;

    /**
    * <p>Account type. Value: 0: visitor; 1: standard; 2: admin.</p>
    */
    @SerializedName("UserType")
    @Expose
    private Long UserType;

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
     * Get <p>GID</p> 
     * @return Gid <p>GID</p>
     */
    public String getGid() {
        return this.Gid;
    }

    /**
     * Set <p>GID</p>
     * @param Gid <p>GID</p>
     */
    public void setGid(String Gid) {
        this.Gid = Gid;
    }

    /**
     * Get <p>Home Directory</p> 
     * @return HomePath <p>Home Directory</p>
     */
    public String getHomePath() {
        return this.HomePath;
    }

    /**
     * Set <p>Home Directory</p>
     * @param HomePath <p>Home Directory</p>
     */
    public void setHomePath(String HomePath) {
        this.HomePath = HomePath;
    }

    /**
     * Get <p>Whether it is a domain account</p> 
     * @return IsDomain <p>Whether it is a domain account</p>
     */
    public Long getIsDomain() {
        return this.IsDomain;
    }

    /**
     * Set <p>Whether it is a domain account</p>
     * @param IsDomain <p>Whether it is a domain account</p>
     */
    public void setIsDomain(Long IsDomain) {
        this.IsDomain = IsDomain;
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
     * Get <p>Whether it is root</p> 
     * @return IsRoot <p>Whether it is root</p>
     */
    public Long getIsRoot() {
        return this.IsRoot;
    }

    /**
     * Set <p>Whether it is root</p>
     * @param IsRoot <p>Whether it is root</p>
     */
    public void setIsRoot(Long IsRoot) {
        this.IsRoot = IsRoot;
    }

    /**
     * Get <p>Whether SSH remote login is allowed</p> 
     * @return IsSshLogin <p>Whether SSH remote login is allowed</p>
     */
    public Long getIsSshLogin() {
        return this.IsSshLogin;
    }

    /**
     * Set <p>Whether SSH remote login is allowed</p>
     * @param IsSshLogin <p>Whether SSH remote login is allowed</p>
     */
    public void setIsSshLogin(Long IsSshLogin) {
        this.IsSshLogin = IsSshLogin;
    }

    /**
     * Get <p>Whether there is sudo permission.</p> 
     * @return IsSudo <p>Whether there is sudo permission.</p>
     */
    public Long getIsSudo() {
        return this.IsSudo;
    }

    /**
     * Set <p>Whether there is sudo permission.</p>
     * @param IsSudo <p>Whether there is sudo permission.</p>
     */
    public void setIsSudo(Long IsSudo) {
        this.IsSudo = IsSudo;
    }

    /**
     * Get <p>Latest login time (Unix timestamp).</p> 
     * @return LastLoginTime <p>Latest login time (Unix timestamp).</p>
     */
    public Long getLastLoginTime() {
        return this.LastLoginTime;
    }

    /**
     * Set <p>Latest login time (Unix timestamp).</p>
     * @param LastLoginTime <p>Latest login time (Unix timestamp).</p>
     */
    public void setLastLoginTime(Long LastLoginTime) {
        this.LastLoginTime = LastLoginTime;
    }

    /**
     * Get <p>Login method.</p> 
     * @return LoginType <p>Login method.</p>
     */
    public String getLoginType() {
        return this.LoginType;
    }

    /**
     * Set <p>Login method.</p>
     * @param LoginType <p>Login method.</p>
     */
    public void setLoginType(String LoginType) {
        this.LoginType = LoginType;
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
     * Get <p>Password modification time.</p> 
     * @return PasswordChangeTime <p>Password modification time.</p>
     */
    public String getPasswordChangeTime() {
        return this.PasswordChangeTime;
    }

    /**
     * Set <p>Password modification time.</p>
     * @param PasswordChangeTime <p>Password modification time.</p>
     */
    public void setPasswordChangeTime(String PasswordChangeTime) {
        this.PasswordChangeTime = PasswordChangeTime;
    }

    /**
     * Get <p>Password expiration time.</p> 
     * @return PasswordDueTime <p>Password expiration time.</p>
     */
    public String getPasswordDueTime() {
        return this.PasswordDueTime;
    }

    /**
     * Set <p>Password expiration time.</p>
     * @param PasswordDueTime <p>Password expiration time.</p>
     */
    public void setPasswordDueTime(String PasswordDueTime) {
        this.PasswordDueTime = PasswordDueTime;
    }

    /**
     * Get <p>Password lockout time (days).</p> 
     * @return PasswordLockDays <p>Password lockout time (days).</p>
     */
    public Long getPasswordLockDays() {
        return this.PasswordLockDays;
    }

    /**
     * Set <p>Password lockout time (days).</p>
     * @param PasswordLockDays <p>Password lockout time (days).</p>
     */
    public void setPasswordLockDays(Long PasswordLockDays) {
        this.PasswordLockDays = PasswordLockDays;
    }

    /**
     * Get <p>Password status</p> 
     * @return PasswordStatus <p>Password status</p>
     */
    public Long getPasswordStatus() {
        return this.PasswordStatus;
    }

    /**
     * Set <p>Password status</p>
     * @param PasswordStatus <p>Password status</p>
     */
    public void setPasswordStatus(Long PasswordStatus) {
        this.PasswordStatus = PasswordStatus;
    }

    /**
     * Get <p>Default shell path</p> 
     * @return Shell <p>Default shell path</p>
     */
    public String getShell() {
        return this.Shell;
    }

    /**
     * Set <p>Default shell path</p>
     * @param Shell <p>Default shell path</p>
     */
    public void setShell(String Shell) {
        this.Shell = Shell;
    }

    /**
     * Get <p>shell logon capability</p> 
     * @return ShellLoginStatus <p>shell logon capability</p>
     */
    public Long getShellLoginStatus() {
        return this.ShellLoginStatus;
    }

    /**
     * Set <p>shell logon capability</p>
     * @param ShellLoginStatus <p>shell logon capability</p>
     */
    public void setShellLoginStatus(Long ShellLoginStatus) {
        this.ShellLoginStatus = ShellLoginStatus;
    }

    /**
     * Get <p>Status.</p> 
     * @return Status <p>Status.</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>Status.</p>
     * @param Status <p>Status.</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>UID</p> 
     * @return Uid <p>UID</p>
     */
    public String getUid() {
        return this.Uid;
    }

    /**
     * Set <p>UID</p>
     * @param Uid <p>UID</p>
     */
    public void setUid(String Uid) {
        this.Uid = Uid;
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
     * Get <p>Account type. Value: 0: visitor; 1: standard; 2: admin.</p> 
     * @return UserType <p>Account type. Value: 0: visitor; 1: standard; 2: admin.</p>
     */
    public Long getUserType() {
        return this.UserType;
    }

    /**
     * Set <p>Account type. Value: 0: visitor; 1: standard; 2: admin.</p>
     * @param UserType <p>Account type. Value: 0: visitor; 1: standard; 2: admin.</p>
     */
    public void setUserType(Long UserType) {
        this.UserType = UserType;
    }

    public MachineUser() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MachineUser(MachineUser source) {
        if (source.FirstTime != null) {
            this.FirstTime = new Long(source.FirstTime);
        }
        if (source.Gid != null) {
            this.Gid = new String(source.Gid);
        }
        if (source.HomePath != null) {
            this.HomePath = new String(source.HomePath);
        }
        if (source.IsDomain != null) {
            this.IsDomain = new Long(source.IsDomain);
        }
        if (source.IsNew != null) {
            this.IsNew = new Long(source.IsNew);
        }
        if (source.IsRoot != null) {
            this.IsRoot = new Long(source.IsRoot);
        }
        if (source.IsSshLogin != null) {
            this.IsSshLogin = new Long(source.IsSshLogin);
        }
        if (source.IsSudo != null) {
            this.IsSudo = new Long(source.IsSudo);
        }
        if (source.LastLoginTime != null) {
            this.LastLoginTime = new Long(source.LastLoginTime);
        }
        if (source.LoginType != null) {
            this.LoginType = new String(source.LoginType);
        }
        if (source.MachineInfo != null) {
            this.MachineInfo = new MachineBaseInfo(source.MachineInfo);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.PasswordChangeTime != null) {
            this.PasswordChangeTime = new String(source.PasswordChangeTime);
        }
        if (source.PasswordDueTime != null) {
            this.PasswordDueTime = new String(source.PasswordDueTime);
        }
        if (source.PasswordLockDays != null) {
            this.PasswordLockDays = new Long(source.PasswordLockDays);
        }
        if (source.PasswordStatus != null) {
            this.PasswordStatus = new Long(source.PasswordStatus);
        }
        if (source.Shell != null) {
            this.Shell = new String(source.Shell);
        }
        if (source.ShellLoginStatus != null) {
            this.ShellLoginStatus = new Long(source.ShellLoginStatus);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.Uid != null) {
            this.Uid = new String(source.Uid);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new Long(source.UpdateTime);
        }
        if (source.UserType != null) {
            this.UserType = new Long(source.UserType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FirstTime", this.FirstTime);
        this.setParamSimple(map, prefix + "Gid", this.Gid);
        this.setParamSimple(map, prefix + "HomePath", this.HomePath);
        this.setParamSimple(map, prefix + "IsDomain", this.IsDomain);
        this.setParamSimple(map, prefix + "IsNew", this.IsNew);
        this.setParamSimple(map, prefix + "IsRoot", this.IsRoot);
        this.setParamSimple(map, prefix + "IsSshLogin", this.IsSshLogin);
        this.setParamSimple(map, prefix + "IsSudo", this.IsSudo);
        this.setParamSimple(map, prefix + "LastLoginTime", this.LastLoginTime);
        this.setParamSimple(map, prefix + "LoginType", this.LoginType);
        this.setParamObj(map, prefix + "MachineInfo.", this.MachineInfo);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "PasswordChangeTime", this.PasswordChangeTime);
        this.setParamSimple(map, prefix + "PasswordDueTime", this.PasswordDueTime);
        this.setParamSimple(map, prefix + "PasswordLockDays", this.PasswordLockDays);
        this.setParamSimple(map, prefix + "PasswordStatus", this.PasswordStatus);
        this.setParamSimple(map, prefix + "Shell", this.Shell);
        this.setParamSimple(map, prefix + "ShellLoginStatus", this.ShellLoginStatus);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "Uid", this.Uid);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "UserType", this.UserType);

    }
}

