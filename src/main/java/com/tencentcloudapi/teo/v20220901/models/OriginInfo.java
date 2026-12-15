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
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class OriginInfo extends AbstractModel {

    /**
    * <p>Origin server type. Valid values:</p><li>IP_DOMAIN: IPV4, IPV6, or domain name origin server;</li><li>COS: Tencent Cloud COS object storage origin server;</li><li>AWS_S3: AWS S3 object storage origin server;</li><li>ORIGIN_GROUP: Origin server group type origin server;</li><li>VOD: Video on Demand;</li><li>SPACE: Origin server offload, currently available only to allowlisted users;</li><li>LB: Load balancer, currently available only to allowlisted users.</li>
    */
    @SerializedName("OriginType")
    @Expose
    private String OriginType;

    /**
    * <p>Origin server address. The value varies depending on the value of OriginType:</p><li>When OriginType = IP_DOMAIN, this parameter is an IPv4, IPv6 address, or domain name;</li><li>When OriginType = COS, this parameter is the access domain name of the COS bucket;</li><li>When OriginType = AWS_S3, this parameter is the access domain name of the S3 bucket;</li><li>When OriginType = ORIGIN_GROUP, this parameter is the origin server group ID; Cross-site referencing of origin server group IDs from other sites is supported;</li><li>When OriginType = VOD, this parameter is the Video on Demand application ID;</li><li>When OriginType = LB, this parameter is the load balancer instance ID, and this feature is currently available only to allowlisted users; Cross-site referencing of load balancer instance IDs from other sites is supported;</li><li>When OriginType = SPACE, this parameter is the origin server offload space ID, and this feature is currently available only to allowlisted users.</li>
    */
    @SerializedName("Origin")
    @Expose
    private String Origin;

    /**
    * <p>Backup origin server group ID. This parameter takes effect only when OriginType = ORIGIN_GROUP. This field is a legacy feature. After it is called, configuration cannot be modified in the console. To use this feature, submit a ticket for consultation.</p>
    */
    @SerializedName("BackupOrigin")
    @Expose
    private String BackupOrigin;

    /**
    * <p>Specifies whether access to private object storage origin servers is allowed. This parameter takes effect only when OriginType = COS or AWS_S3. Valid values:</p><li>on: Use private authentication;</li><li>off: Do not use private authentication.</li>If this field is not specified, the default value 'off' will be used.
    */
    @SerializedName("PrivateAccess")
    @Expose
    private String PrivateAccess;

    /**
    * <p>Private authentication parameter. This parameter takes effect only when PrivateAccess = on.</p>
    */
    @SerializedName("PrivateParameters")
    @Expose
    private PrivateParameter [] PrivateParameters;

    /**
    * <p>Custom origin-pull HOST header. This parameter takes effect only when OriginType = IP_DOMAIN. When OriginType is another origin server type, this parameter is not required and will cause an error if passed.<br>When OriginType = COS or AWS_S3, the origin-pull HOST header will be the same as the origin server domain name.<br>When OriginType = ORIGIN_GROUP, the origin-pull HOST header follows the configuration within the origin server group. If not configured, it defaults to the acceleration domain name.<br>When OriginType = VOD or SPACE, this header does not need to be configured and takes effect based on the corresponding origin-pull domain name.</p>
    */
    @SerializedName("HostHeader")
    @Expose
    private String HostHeader;

    /**
    * <p>VODEO sub-application ID. This parameter is required when OriginType = VODEO.</p>
    */
    @SerializedName("VodeoSubAppId")
    @Expose
    private Long VodeoSubAppId;

    /**
    * <p>VODEO distribution scope. This parameter is required when OriginType = VODEO. Valid values:</p><li>All: All buckets under the current application;</li> <li>Bucket: A specified bucket.</li>
    */
    @SerializedName("VodeoDistributionRange")
    @Expose
    private String VodeoDistributionRange;

    /**
    * <p>VODEO bucket ID. This parameter is required when OriginType = VODEO and VodeoDistributionRange = Bucket.</p>
    */
    @SerializedName("VodeoBucketId")
    @Expose
    private String VodeoBucketId;

    /**
    * <p>Video on Demand origin-pull scope. This parameter takes effect when OriginType = VOD. Valid values:<li>all: All files within the Video on Demand application corresponding to the current origin server;</li><li>bucket: Files within a specified bucket under the Video on Demand application corresponding to the current origin server. The bucket is specified by the parameter VodBucketId.</li>If this field is not specified, the default value 'all' will be used.</p>
    */
    @SerializedName("VodOriginScope")
    @Expose
    private String VodOriginScope;

    /**
    * <p>VOD bucket ID. This parameter is required when OriginType = VOD and VodOriginScope = bucket. Data source: storage ID of the bucket under the Video on Demand professional edition application.</p>
    */
    @SerializedName("VodBucketId")
    @Expose
    private String VodBucketId;

    /**
     * Get <p>Origin server type. Valid values:</p><li>IP_DOMAIN: IPV4, IPV6, or domain name origin server;</li><li>COS: Tencent Cloud COS object storage origin server;</li><li>AWS_S3: AWS S3 object storage origin server;</li><li>ORIGIN_GROUP: Origin server group type origin server;</li><li>VOD: Video on Demand;</li><li>SPACE: Origin server offload, currently available only to allowlisted users;</li><li>LB: Load balancer, currently available only to allowlisted users.</li> 
     * @return OriginType <p>Origin server type. Valid values:</p><li>IP_DOMAIN: IPV4, IPV6, or domain name origin server;</li><li>COS: Tencent Cloud COS object storage origin server;</li><li>AWS_S3: AWS S3 object storage origin server;</li><li>ORIGIN_GROUP: Origin server group type origin server;</li><li>VOD: Video on Demand;</li><li>SPACE: Origin server offload, currently available only to allowlisted users;</li><li>LB: Load balancer, currently available only to allowlisted users.</li>
     */
    public String getOriginType() {
        return this.OriginType;
    }

    /**
     * Set <p>Origin server type. Valid values:</p><li>IP_DOMAIN: IPV4, IPV6, or domain name origin server;</li><li>COS: Tencent Cloud COS object storage origin server;</li><li>AWS_S3: AWS S3 object storage origin server;</li><li>ORIGIN_GROUP: Origin server group type origin server;</li><li>VOD: Video on Demand;</li><li>SPACE: Origin server offload, currently available only to allowlisted users;</li><li>LB: Load balancer, currently available only to allowlisted users.</li>
     * @param OriginType <p>Origin server type. Valid values:</p><li>IP_DOMAIN: IPV4, IPV6, or domain name origin server;</li><li>COS: Tencent Cloud COS object storage origin server;</li><li>AWS_S3: AWS S3 object storage origin server;</li><li>ORIGIN_GROUP: Origin server group type origin server;</li><li>VOD: Video on Demand;</li><li>SPACE: Origin server offload, currently available only to allowlisted users;</li><li>LB: Load balancer, currently available only to allowlisted users.</li>
     */
    public void setOriginType(String OriginType) {
        this.OriginType = OriginType;
    }

    /**
     * Get <p>Origin server address. The value varies depending on the value of OriginType:</p><li>When OriginType = IP_DOMAIN, this parameter is an IPv4, IPv6 address, or domain name;</li><li>When OriginType = COS, this parameter is the access domain name of the COS bucket;</li><li>When OriginType = AWS_S3, this parameter is the access domain name of the S3 bucket;</li><li>When OriginType = ORIGIN_GROUP, this parameter is the origin server group ID; Cross-site referencing of origin server group IDs from other sites is supported;</li><li>When OriginType = VOD, this parameter is the Video on Demand application ID;</li><li>When OriginType = LB, this parameter is the load balancer instance ID, and this feature is currently available only to allowlisted users; Cross-site referencing of load balancer instance IDs from other sites is supported;</li><li>When OriginType = SPACE, this parameter is the origin server offload space ID, and this feature is currently available only to allowlisted users.</li> 
     * @return Origin <p>Origin server address. The value varies depending on the value of OriginType:</p><li>When OriginType = IP_DOMAIN, this parameter is an IPv4, IPv6 address, or domain name;</li><li>When OriginType = COS, this parameter is the access domain name of the COS bucket;</li><li>When OriginType = AWS_S3, this parameter is the access domain name of the S3 bucket;</li><li>When OriginType = ORIGIN_GROUP, this parameter is the origin server group ID; Cross-site referencing of origin server group IDs from other sites is supported;</li><li>When OriginType = VOD, this parameter is the Video on Demand application ID;</li><li>When OriginType = LB, this parameter is the load balancer instance ID, and this feature is currently available only to allowlisted users; Cross-site referencing of load balancer instance IDs from other sites is supported;</li><li>When OriginType = SPACE, this parameter is the origin server offload space ID, and this feature is currently available only to allowlisted users.</li>
     */
    public String getOrigin() {
        return this.Origin;
    }

    /**
     * Set <p>Origin server address. The value varies depending on the value of OriginType:</p><li>When OriginType = IP_DOMAIN, this parameter is an IPv4, IPv6 address, or domain name;</li><li>When OriginType = COS, this parameter is the access domain name of the COS bucket;</li><li>When OriginType = AWS_S3, this parameter is the access domain name of the S3 bucket;</li><li>When OriginType = ORIGIN_GROUP, this parameter is the origin server group ID; Cross-site referencing of origin server group IDs from other sites is supported;</li><li>When OriginType = VOD, this parameter is the Video on Demand application ID;</li><li>When OriginType = LB, this parameter is the load balancer instance ID, and this feature is currently available only to allowlisted users; Cross-site referencing of load balancer instance IDs from other sites is supported;</li><li>When OriginType = SPACE, this parameter is the origin server offload space ID, and this feature is currently available only to allowlisted users.</li>
     * @param Origin <p>Origin server address. The value varies depending on the value of OriginType:</p><li>When OriginType = IP_DOMAIN, this parameter is an IPv4, IPv6 address, or domain name;</li><li>When OriginType = COS, this parameter is the access domain name of the COS bucket;</li><li>When OriginType = AWS_S3, this parameter is the access domain name of the S3 bucket;</li><li>When OriginType = ORIGIN_GROUP, this parameter is the origin server group ID; Cross-site referencing of origin server group IDs from other sites is supported;</li><li>When OriginType = VOD, this parameter is the Video on Demand application ID;</li><li>When OriginType = LB, this parameter is the load balancer instance ID, and this feature is currently available only to allowlisted users; Cross-site referencing of load balancer instance IDs from other sites is supported;</li><li>When OriginType = SPACE, this parameter is the origin server offload space ID, and this feature is currently available only to allowlisted users.</li>
     */
    public void setOrigin(String Origin) {
        this.Origin = Origin;
    }

    /**
     * Get <p>Backup origin server group ID. This parameter takes effect only when OriginType = ORIGIN_GROUP. This field is a legacy feature. After it is called, configuration cannot be modified in the console. To use this feature, submit a ticket for consultation.</p> 
     * @return BackupOrigin <p>Backup origin server group ID. This parameter takes effect only when OriginType = ORIGIN_GROUP. This field is a legacy feature. After it is called, configuration cannot be modified in the console. To use this feature, submit a ticket for consultation.</p>
     */
    public String getBackupOrigin() {
        return this.BackupOrigin;
    }

    /**
     * Set <p>Backup origin server group ID. This parameter takes effect only when OriginType = ORIGIN_GROUP. This field is a legacy feature. After it is called, configuration cannot be modified in the console. To use this feature, submit a ticket for consultation.</p>
     * @param BackupOrigin <p>Backup origin server group ID. This parameter takes effect only when OriginType = ORIGIN_GROUP. This field is a legacy feature. After it is called, configuration cannot be modified in the console. To use this feature, submit a ticket for consultation.</p>
     */
    public void setBackupOrigin(String BackupOrigin) {
        this.BackupOrigin = BackupOrigin;
    }

    /**
     * Get <p>Specifies whether access to private object storage origin servers is allowed. This parameter takes effect only when OriginType = COS or AWS_S3. Valid values:</p><li>on: Use private authentication;</li><li>off: Do not use private authentication.</li>If this field is not specified, the default value 'off' will be used. 
     * @return PrivateAccess <p>Specifies whether access to private object storage origin servers is allowed. This parameter takes effect only when OriginType = COS or AWS_S3. Valid values:</p><li>on: Use private authentication;</li><li>off: Do not use private authentication.</li>If this field is not specified, the default value 'off' will be used.
     */
    public String getPrivateAccess() {
        return this.PrivateAccess;
    }

    /**
     * Set <p>Specifies whether access to private object storage origin servers is allowed. This parameter takes effect only when OriginType = COS or AWS_S3. Valid values:</p><li>on: Use private authentication;</li><li>off: Do not use private authentication.</li>If this field is not specified, the default value 'off' will be used.
     * @param PrivateAccess <p>Specifies whether access to private object storage origin servers is allowed. This parameter takes effect only when OriginType = COS or AWS_S3. Valid values:</p><li>on: Use private authentication;</li><li>off: Do not use private authentication.</li>If this field is not specified, the default value 'off' will be used.
     */
    public void setPrivateAccess(String PrivateAccess) {
        this.PrivateAccess = PrivateAccess;
    }

    /**
     * Get <p>Private authentication parameter. This parameter takes effect only when PrivateAccess = on.</p> 
     * @return PrivateParameters <p>Private authentication parameter. This parameter takes effect only when PrivateAccess = on.</p>
     */
    public PrivateParameter [] getPrivateParameters() {
        return this.PrivateParameters;
    }

    /**
     * Set <p>Private authentication parameter. This parameter takes effect only when PrivateAccess = on.</p>
     * @param PrivateParameters <p>Private authentication parameter. This parameter takes effect only when PrivateAccess = on.</p>
     */
    public void setPrivateParameters(PrivateParameter [] PrivateParameters) {
        this.PrivateParameters = PrivateParameters;
    }

    /**
     * Get <p>Custom origin-pull HOST header. This parameter takes effect only when OriginType = IP_DOMAIN. When OriginType is another origin server type, this parameter is not required and will cause an error if passed.<br>When OriginType = COS or AWS_S3, the origin-pull HOST header will be the same as the origin server domain name.<br>When OriginType = ORIGIN_GROUP, the origin-pull HOST header follows the configuration within the origin server group. If not configured, it defaults to the acceleration domain name.<br>When OriginType = VOD or SPACE, this header does not need to be configured and takes effect based on the corresponding origin-pull domain name.</p> 
     * @return HostHeader <p>Custom origin-pull HOST header. This parameter takes effect only when OriginType = IP_DOMAIN. When OriginType is another origin server type, this parameter is not required and will cause an error if passed.<br>When OriginType = COS or AWS_S3, the origin-pull HOST header will be the same as the origin server domain name.<br>When OriginType = ORIGIN_GROUP, the origin-pull HOST header follows the configuration within the origin server group. If not configured, it defaults to the acceleration domain name.<br>When OriginType = VOD or SPACE, this header does not need to be configured and takes effect based on the corresponding origin-pull domain name.</p>
     */
    public String getHostHeader() {
        return this.HostHeader;
    }

    /**
     * Set <p>Custom origin-pull HOST header. This parameter takes effect only when OriginType = IP_DOMAIN. When OriginType is another origin server type, this parameter is not required and will cause an error if passed.<br>When OriginType = COS or AWS_S3, the origin-pull HOST header will be the same as the origin server domain name.<br>When OriginType = ORIGIN_GROUP, the origin-pull HOST header follows the configuration within the origin server group. If not configured, it defaults to the acceleration domain name.<br>When OriginType = VOD or SPACE, this header does not need to be configured and takes effect based on the corresponding origin-pull domain name.</p>
     * @param HostHeader <p>Custom origin-pull HOST header. This parameter takes effect only when OriginType = IP_DOMAIN. When OriginType is another origin server type, this parameter is not required and will cause an error if passed.<br>When OriginType = COS or AWS_S3, the origin-pull HOST header will be the same as the origin server domain name.<br>When OriginType = ORIGIN_GROUP, the origin-pull HOST header follows the configuration within the origin server group. If not configured, it defaults to the acceleration domain name.<br>When OriginType = VOD or SPACE, this header does not need to be configured and takes effect based on the corresponding origin-pull domain name.</p>
     */
    public void setHostHeader(String HostHeader) {
        this.HostHeader = HostHeader;
    }

    /**
     * Get <p>VODEO sub-application ID. This parameter is required when OriginType = VODEO.</p> 
     * @return VodeoSubAppId <p>VODEO sub-application ID. This parameter is required when OriginType = VODEO.</p>
     * @deprecated
     */
    @Deprecated
    public Long getVodeoSubAppId() {
        return this.VodeoSubAppId;
    }

    /**
     * Set <p>VODEO sub-application ID. This parameter is required when OriginType = VODEO.</p>
     * @param VodeoSubAppId <p>VODEO sub-application ID. This parameter is required when OriginType = VODEO.</p>
     * @deprecated
     */
    @Deprecated
    public void setVodeoSubAppId(Long VodeoSubAppId) {
        this.VodeoSubAppId = VodeoSubAppId;
    }

    /**
     * Get <p>VODEO distribution scope. This parameter is required when OriginType = VODEO. Valid values:</p><li>All: All buckets under the current application;</li> <li>Bucket: A specified bucket.</li> 
     * @return VodeoDistributionRange <p>VODEO distribution scope. This parameter is required when OriginType = VODEO. Valid values:</p><li>All: All buckets under the current application;</li> <li>Bucket: A specified bucket.</li>
     * @deprecated
     */
    @Deprecated
    public String getVodeoDistributionRange() {
        return this.VodeoDistributionRange;
    }

    /**
     * Set <p>VODEO distribution scope. This parameter is required when OriginType = VODEO. Valid values:</p><li>All: All buckets under the current application;</li> <li>Bucket: A specified bucket.</li>
     * @param VodeoDistributionRange <p>VODEO distribution scope. This parameter is required when OriginType = VODEO. Valid values:</p><li>All: All buckets under the current application;</li> <li>Bucket: A specified bucket.</li>
     * @deprecated
     */
    @Deprecated
    public void setVodeoDistributionRange(String VodeoDistributionRange) {
        this.VodeoDistributionRange = VodeoDistributionRange;
    }

    /**
     * Get <p>VODEO bucket ID. This parameter is required when OriginType = VODEO and VodeoDistributionRange = Bucket.</p> 
     * @return VodeoBucketId <p>VODEO bucket ID. This parameter is required when OriginType = VODEO and VodeoDistributionRange = Bucket.</p>
     * @deprecated
     */
    @Deprecated
    public String getVodeoBucketId() {
        return this.VodeoBucketId;
    }

    /**
     * Set <p>VODEO bucket ID. This parameter is required when OriginType = VODEO and VodeoDistributionRange = Bucket.</p>
     * @param VodeoBucketId <p>VODEO bucket ID. This parameter is required when OriginType = VODEO and VodeoDistributionRange = Bucket.</p>
     * @deprecated
     */
    @Deprecated
    public void setVodeoBucketId(String VodeoBucketId) {
        this.VodeoBucketId = VodeoBucketId;
    }

    /**
     * Get <p>Video on Demand origin-pull scope. This parameter takes effect when OriginType = VOD. Valid values:<li>all: All files within the Video on Demand application corresponding to the current origin server;</li><li>bucket: Files within a specified bucket under the Video on Demand application corresponding to the current origin server. The bucket is specified by the parameter VodBucketId.</li>If this field is not specified, the default value 'all' will be used.</p> 
     * @return VodOriginScope <p>Video on Demand origin-pull scope. This parameter takes effect when OriginType = VOD. Valid values:<li>all: All files within the Video on Demand application corresponding to the current origin server;</li><li>bucket: Files within a specified bucket under the Video on Demand application corresponding to the current origin server. The bucket is specified by the parameter VodBucketId.</li>If this field is not specified, the default value 'all' will be used.</p>
     */
    public String getVodOriginScope() {
        return this.VodOriginScope;
    }

    /**
     * Set <p>Video on Demand origin-pull scope. This parameter takes effect when OriginType = VOD. Valid values:<li>all: All files within the Video on Demand application corresponding to the current origin server;</li><li>bucket: Files within a specified bucket under the Video on Demand application corresponding to the current origin server. The bucket is specified by the parameter VodBucketId.</li>If this field is not specified, the default value 'all' will be used.</p>
     * @param VodOriginScope <p>Video on Demand origin-pull scope. This parameter takes effect when OriginType = VOD. Valid values:<li>all: All files within the Video on Demand application corresponding to the current origin server;</li><li>bucket: Files within a specified bucket under the Video on Demand application corresponding to the current origin server. The bucket is specified by the parameter VodBucketId.</li>If this field is not specified, the default value 'all' will be used.</p>
     */
    public void setVodOriginScope(String VodOriginScope) {
        this.VodOriginScope = VodOriginScope;
    }

    /**
     * Get <p>VOD bucket ID. This parameter is required when OriginType = VOD and VodOriginScope = bucket. Data source: storage ID of the bucket under the Video on Demand professional edition application.</p> 
     * @return VodBucketId <p>VOD bucket ID. This parameter is required when OriginType = VOD and VodOriginScope = bucket. Data source: storage ID of the bucket under the Video on Demand professional edition application.</p>
     */
    public String getVodBucketId() {
        return this.VodBucketId;
    }

    /**
     * Set <p>VOD bucket ID. This parameter is required when OriginType = VOD and VodOriginScope = bucket. Data source: storage ID of the bucket under the Video on Demand professional edition application.</p>
     * @param VodBucketId <p>VOD bucket ID. This parameter is required when OriginType = VOD and VodOriginScope = bucket. Data source: storage ID of the bucket under the Video on Demand professional edition application.</p>
     */
    public void setVodBucketId(String VodBucketId) {
        this.VodBucketId = VodBucketId;
    }

    public OriginInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public OriginInfo(OriginInfo source) {
        if (source.OriginType != null) {
            this.OriginType = new String(source.OriginType);
        }
        if (source.Origin != null) {
            this.Origin = new String(source.Origin);
        }
        if (source.BackupOrigin != null) {
            this.BackupOrigin = new String(source.BackupOrigin);
        }
        if (source.PrivateAccess != null) {
            this.PrivateAccess = new String(source.PrivateAccess);
        }
        if (source.PrivateParameters != null) {
            this.PrivateParameters = new PrivateParameter[source.PrivateParameters.length];
            for (int i = 0; i < source.PrivateParameters.length; i++) {
                this.PrivateParameters[i] = new PrivateParameter(source.PrivateParameters[i]);
            }
        }
        if (source.HostHeader != null) {
            this.HostHeader = new String(source.HostHeader);
        }
        if (source.VodeoSubAppId != null) {
            this.VodeoSubAppId = new Long(source.VodeoSubAppId);
        }
        if (source.VodeoDistributionRange != null) {
            this.VodeoDistributionRange = new String(source.VodeoDistributionRange);
        }
        if (source.VodeoBucketId != null) {
            this.VodeoBucketId = new String(source.VodeoBucketId);
        }
        if (source.VodOriginScope != null) {
            this.VodOriginScope = new String(source.VodOriginScope);
        }
        if (source.VodBucketId != null) {
            this.VodBucketId = new String(source.VodBucketId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "OriginType", this.OriginType);
        this.setParamSimple(map, prefix + "Origin", this.Origin);
        this.setParamSimple(map, prefix + "BackupOrigin", this.BackupOrigin);
        this.setParamSimple(map, prefix + "PrivateAccess", this.PrivateAccess);
        this.setParamArrayObj(map, prefix + "PrivateParameters.", this.PrivateParameters);
        this.setParamSimple(map, prefix + "HostHeader", this.HostHeader);
        this.setParamSimple(map, prefix + "VodeoSubAppId", this.VodeoSubAppId);
        this.setParamSimple(map, prefix + "VodeoDistributionRange", this.VodeoDistributionRange);
        this.setParamSimple(map, prefix + "VodeoBucketId", this.VodeoBucketId);
        this.setParamSimple(map, prefix + "VodOriginScope", this.VodOriginScope);
        this.setParamSimple(map, prefix + "VodBucketId", this.VodBucketId);

    }
}

