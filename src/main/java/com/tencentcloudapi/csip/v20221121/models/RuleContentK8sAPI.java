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

public class RuleContentK8sAPI extends AbstractModel {

    /**
    * <p>Requested resource.</p>
    */
    @SerializedName("RequestURI")
    @Expose
    private String RequestURI;

    /**
    * <p>Operation type.</p>
    */
    @SerializedName("Verb")
    @Expose
    private String Verb;

    /**
    * <p>User who initiated the request.</p>
    */
    @SerializedName("RequestUser")
    @Expose
    private String RequestUser;

    /**
    * <p>User agent.</p>
    */
    @SerializedName("UserAgent")
    @Expose
    private String UserAgent;

    /**
    * <p>Source IP.</p>
    */
    @SerializedName("SourceIPS")
    @Expose
    private String SourceIPS;

    /**
    * <p>Response status code.</p>
    */
    @SerializedName("ResponseStatusCode")
    @Expose
    private String ResponseStatusCode;

    /**
    * <p>Request data.</p>
    */
    @SerializedName("RequestObject")
    @Expose
    private String RequestObject;

    /**
    * <p>Response data.</p>
    */
    @SerializedName("ResponseObject")
    @Expose
    private String ResponseObject;

    /**
    * <p>Mount a host directory.</p>
    */
    @SerializedName("MountHostDir")
    @Expose
    private String MountHostDir;

    /**
    * <p>Pod name or IP.</p>
    */
    @SerializedName("PodNameIP")
    @Expose
    private String PodNameIP;

    /**
    * <p>Audit log ID.</p>
    */
    @SerializedName("AuditID")
    @Expose
    private String AuditID;

    /**
     * Get <p>Requested resource.</p> 
     * @return RequestURI <p>Requested resource.</p>
     */
    public String getRequestURI() {
        return this.RequestURI;
    }

    /**
     * Set <p>Requested resource.</p>
     * @param RequestURI <p>Requested resource.</p>
     */
    public void setRequestURI(String RequestURI) {
        this.RequestURI = RequestURI;
    }

    /**
     * Get <p>Operation type.</p> 
     * @return Verb <p>Operation type.</p>
     */
    public String getVerb() {
        return this.Verb;
    }

    /**
     * Set <p>Operation type.</p>
     * @param Verb <p>Operation type.</p>
     */
    public void setVerb(String Verb) {
        this.Verb = Verb;
    }

    /**
     * Get <p>User who initiated the request.</p> 
     * @return RequestUser <p>User who initiated the request.</p>
     */
    public String getRequestUser() {
        return this.RequestUser;
    }

    /**
     * Set <p>User who initiated the request.</p>
     * @param RequestUser <p>User who initiated the request.</p>
     */
    public void setRequestUser(String RequestUser) {
        this.RequestUser = RequestUser;
    }

    /**
     * Get <p>User agent.</p> 
     * @return UserAgent <p>User agent.</p>
     */
    public String getUserAgent() {
        return this.UserAgent;
    }

    /**
     * Set <p>User agent.</p>
     * @param UserAgent <p>User agent.</p>
     */
    public void setUserAgent(String UserAgent) {
        this.UserAgent = UserAgent;
    }

    /**
     * Get <p>Source IP.</p> 
     * @return SourceIPS <p>Source IP.</p>
     */
    public String getSourceIPS() {
        return this.SourceIPS;
    }

    /**
     * Set <p>Source IP.</p>
     * @param SourceIPS <p>Source IP.</p>
     */
    public void setSourceIPS(String SourceIPS) {
        this.SourceIPS = SourceIPS;
    }

    /**
     * Get <p>Response status code.</p> 
     * @return ResponseStatusCode <p>Response status code.</p>
     */
    public String getResponseStatusCode() {
        return this.ResponseStatusCode;
    }

    /**
     * Set <p>Response status code.</p>
     * @param ResponseStatusCode <p>Response status code.</p>
     */
    public void setResponseStatusCode(String ResponseStatusCode) {
        this.ResponseStatusCode = ResponseStatusCode;
    }

    /**
     * Get <p>Request data.</p> 
     * @return RequestObject <p>Request data.</p>
     */
    public String getRequestObject() {
        return this.RequestObject;
    }

    /**
     * Set <p>Request data.</p>
     * @param RequestObject <p>Request data.</p>
     */
    public void setRequestObject(String RequestObject) {
        this.RequestObject = RequestObject;
    }

    /**
     * Get <p>Response data.</p> 
     * @return ResponseObject <p>Response data.</p>
     */
    public String getResponseObject() {
        return this.ResponseObject;
    }

    /**
     * Set <p>Response data.</p>
     * @param ResponseObject <p>Response data.</p>
     */
    public void setResponseObject(String ResponseObject) {
        this.ResponseObject = ResponseObject;
    }

    /**
     * Get <p>Mount a host directory.</p> 
     * @return MountHostDir <p>Mount a host directory.</p>
     */
    public String getMountHostDir() {
        return this.MountHostDir;
    }

    /**
     * Set <p>Mount a host directory.</p>
     * @param MountHostDir <p>Mount a host directory.</p>
     */
    public void setMountHostDir(String MountHostDir) {
        this.MountHostDir = MountHostDir;
    }

    /**
     * Get <p>Pod name or IP.</p> 
     * @return PodNameIP <p>Pod name or IP.</p>
     */
    public String getPodNameIP() {
        return this.PodNameIP;
    }

    /**
     * Set <p>Pod name or IP.</p>
     * @param PodNameIP <p>Pod name or IP.</p>
     */
    public void setPodNameIP(String PodNameIP) {
        this.PodNameIP = PodNameIP;
    }

    /**
     * Get <p>Audit log ID.</p> 
     * @return AuditID <p>Audit log ID.</p>
     */
    public String getAuditID() {
        return this.AuditID;
    }

    /**
     * Set <p>Audit log ID.</p>
     * @param AuditID <p>Audit log ID.</p>
     */
    public void setAuditID(String AuditID) {
        this.AuditID = AuditID;
    }

    public RuleContentK8sAPI() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public RuleContentK8sAPI(RuleContentK8sAPI source) {
        if (source.RequestURI != null) {
            this.RequestURI = new String(source.RequestURI);
        }
        if (source.Verb != null) {
            this.Verb = new String(source.Verb);
        }
        if (source.RequestUser != null) {
            this.RequestUser = new String(source.RequestUser);
        }
        if (source.UserAgent != null) {
            this.UserAgent = new String(source.UserAgent);
        }
        if (source.SourceIPS != null) {
            this.SourceIPS = new String(source.SourceIPS);
        }
        if (source.ResponseStatusCode != null) {
            this.ResponseStatusCode = new String(source.ResponseStatusCode);
        }
        if (source.RequestObject != null) {
            this.RequestObject = new String(source.RequestObject);
        }
        if (source.ResponseObject != null) {
            this.ResponseObject = new String(source.ResponseObject);
        }
        if (source.MountHostDir != null) {
            this.MountHostDir = new String(source.MountHostDir);
        }
        if (source.PodNameIP != null) {
            this.PodNameIP = new String(source.PodNameIP);
        }
        if (source.AuditID != null) {
            this.AuditID = new String(source.AuditID);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "RequestURI", this.RequestURI);
        this.setParamSimple(map, prefix + "Verb", this.Verb);
        this.setParamSimple(map, prefix + "RequestUser", this.RequestUser);
        this.setParamSimple(map, prefix + "UserAgent", this.UserAgent);
        this.setParamSimple(map, prefix + "SourceIPS", this.SourceIPS);
        this.setParamSimple(map, prefix + "ResponseStatusCode", this.ResponseStatusCode);
        this.setParamSimple(map, prefix + "RequestObject", this.RequestObject);
        this.setParamSimple(map, prefix + "ResponseObject", this.ResponseObject);
        this.setParamSimple(map, prefix + "MountHostDir", this.MountHostDir);
        this.setParamSimple(map, prefix + "PodNameIP", this.PodNameIP);
        this.setParamSimple(map, prefix + "AuditID", this.AuditID);

    }
}

