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
package com.tencentcloudapi.cynosdb.v20190107.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CertDetail extends AbstractModel {

    /**
    * <p>Certificate ID</p>
    */
    @SerializedName("CertId")
    @Expose
    private String CertId;

    /**
    * <p>Certificate alias</p>
    */
    @SerializedName("Alias")
    @Expose
    private String Alias;

    /**
    * <p>Primary domain bound to the certificate</p>
    */
    @SerializedName("Domain")
    @Expose
    private String Domain;

    /**
    * <p>Certificate source</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * <p>Expiration time (second-level timestamp)</p><p>Unit: second</p>
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>Remaining days before certificate expiration</p>
    */
    @SerializedName("RemainDays")
    @Expose
    private Long RemainDays;

    /**
    * <p>Certificate status. 1 indicates approved.</p>
    */
    @SerializedName("CertStatus")
    @Expose
    private Long CertStatus;

    /**
     * Get <p>Certificate ID</p> 
     * @return CertId <p>Certificate ID</p>
     */
    public String getCertId() {
        return this.CertId;
    }

    /**
     * Set <p>Certificate ID</p>
     * @param CertId <p>Certificate ID</p>
     */
    public void setCertId(String CertId) {
        this.CertId = CertId;
    }

    /**
     * Get <p>Certificate alias</p> 
     * @return Alias <p>Certificate alias</p>
     */
    public String getAlias() {
        return this.Alias;
    }

    /**
     * Set <p>Certificate alias</p>
     * @param Alias <p>Certificate alias</p>
     */
    public void setAlias(String Alias) {
        this.Alias = Alias;
    }

    /**
     * Get <p>Primary domain bound to the certificate</p> 
     * @return Domain <p>Primary domain bound to the certificate</p>
     */
    public String getDomain() {
        return this.Domain;
    }

    /**
     * Set <p>Primary domain bound to the certificate</p>
     * @param Domain <p>Primary domain bound to the certificate</p>
     */
    public void setDomain(String Domain) {
        this.Domain = Domain;
    }

    /**
     * Get <p>Certificate source</p> 
     * @return Source <p>Certificate source</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>Certificate source</p>
     * @param Source <p>Certificate source</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get <p>Expiration time (second-level timestamp)</p><p>Unit: second</p> 
     * @return EndTime <p>Expiration time (second-level timestamp)</p><p>Unit: second</p>
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>Expiration time (second-level timestamp)</p><p>Unit: second</p>
     * @param EndTime <p>Expiration time (second-level timestamp)</p><p>Unit: second</p>
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>Remaining days before certificate expiration</p> 
     * @return RemainDays <p>Remaining days before certificate expiration</p>
     */
    public Long getRemainDays() {
        return this.RemainDays;
    }

    /**
     * Set <p>Remaining days before certificate expiration</p>
     * @param RemainDays <p>Remaining days before certificate expiration</p>
     */
    public void setRemainDays(Long RemainDays) {
        this.RemainDays = RemainDays;
    }

    /**
     * Get <p>Certificate status. 1 indicates approved.</p> 
     * @return CertStatus <p>Certificate status. 1 indicates approved.</p>
     */
    public Long getCertStatus() {
        return this.CertStatus;
    }

    /**
     * Set <p>Certificate status. 1 indicates approved.</p>
     * @param CertStatus <p>Certificate status. 1 indicates approved.</p>
     */
    public void setCertStatus(Long CertStatus) {
        this.CertStatus = CertStatus;
    }

    public CertDetail() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CertDetail(CertDetail source) {
        if (source.CertId != null) {
            this.CertId = new String(source.CertId);
        }
        if (source.Alias != null) {
            this.Alias = new String(source.Alias);
        }
        if (source.Domain != null) {
            this.Domain = new String(source.Domain);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.RemainDays != null) {
            this.RemainDays = new Long(source.RemainDays);
        }
        if (source.CertStatus != null) {
            this.CertStatus = new Long(source.CertStatus);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CertId", this.CertId);
        this.setParamSimple(map, prefix + "Alias", this.Alias);
        this.setParamSimple(map, prefix + "Domain", this.Domain);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamSimple(map, prefix + "RemainDays", this.RemainDays);
        this.setParamSimple(map, prefix + "CertStatus", this.CertStatus);

    }
}

