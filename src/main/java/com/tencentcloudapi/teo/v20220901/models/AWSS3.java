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

public class AWSS3 extends AbstractModel {

    /**
    * <p>Service endpoint domain name corresponding to the AWS S3 bucket. For valid values, see <a href="https://docs.aws.amazon.com/zh_cn/general/latest/gr/rande.html#regional-endpoints">AWS service endpoints</a>. For example: s3.us-west-2.amazonaws.com.</p>
    */
    @SerializedName("Endpoint")
    @Expose
    private String Endpoint;

    /**
    * <p>Name of the AWS S3 bucket. You can view the bucket name in the Buckets list in the AWS S3 console.<br>The name must be 3–63 characters in length, and can contain only lowercase letters, digits, periods (.), and hyphens (-). It must start and end with a letter or digit.</p>
    */
    @SerializedName("BucketName")
    @Expose
    private String BucketName;

    /**
    * <p>Directory path in the AWS S3 bucket where log files are stored. Use <code>/</code> as the separator to create multi-level directories. Relative path segments such as <code>./..</code> are not allowed. The total path length cannot exceed 1024 bytes.<br>If the directory path exists, it will be used directly. If it does not exist, it will be created automatically.<br>Directory names can contain only letters, digits, and <code>!-_.*&#39;()</code>.<br>Example: <code>eo-logs/l7-access-logs</code>.</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>ARN of the IAM role that authorizes EdgeOne to access the AWS S3 bucket.<br>You need to first create an IAM role in your AWS account that grants EdgeOne write permissions (for creation details, see <a href="https://www.tencentcloud.com/document/product/1552/96007?from_cn_redirect=1">Shipping to AWS S3</a>). After creation, you can view and copy the ARN of the role at the top of the role details page in the AWS IAM console.<br>Example: <code>arn:aws:iam::123456789012:role/eo-logs</code>.</p>
    */
    @SerializedName("RoleARN")
    @Expose
    private String RoleARN;

    /**
    * <p>Data compression type. Valid values: <ul><li> gzip: gzip compression.</li></ul>If this parameter is not specified, compression is not enabled.</p>
    */
    @SerializedName("CompressType")
    @Expose
    private String CompressType;

    /**
     * Get <p>Service endpoint domain name corresponding to the AWS S3 bucket. For valid values, see <a href="https://docs.aws.amazon.com/zh_cn/general/latest/gr/rande.html#regional-endpoints">AWS service endpoints</a>. For example: s3.us-west-2.amazonaws.com.</p> 
     * @return Endpoint <p>Service endpoint domain name corresponding to the AWS S3 bucket. For valid values, see <a href="https://docs.aws.amazon.com/zh_cn/general/latest/gr/rande.html#regional-endpoints">AWS service endpoints</a>. For example: s3.us-west-2.amazonaws.com.</p>
     */
    public String getEndpoint() {
        return this.Endpoint;
    }

    /**
     * Set <p>Service endpoint domain name corresponding to the AWS S3 bucket. For valid values, see <a href="https://docs.aws.amazon.com/zh_cn/general/latest/gr/rande.html#regional-endpoints">AWS service endpoints</a>. For example: s3.us-west-2.amazonaws.com.</p>
     * @param Endpoint <p>Service endpoint domain name corresponding to the AWS S3 bucket. For valid values, see <a href="https://docs.aws.amazon.com/zh_cn/general/latest/gr/rande.html#regional-endpoints">AWS service endpoints</a>. For example: s3.us-west-2.amazonaws.com.</p>
     */
    public void setEndpoint(String Endpoint) {
        this.Endpoint = Endpoint;
    }

    /**
     * Get <p>Name of the AWS S3 bucket. You can view the bucket name in the Buckets list in the AWS S3 console.<br>The name must be 3–63 characters in length, and can contain only lowercase letters, digits, periods (.), and hyphens (-). It must start and end with a letter or digit.</p> 
     * @return BucketName <p>Name of the AWS S3 bucket. You can view the bucket name in the Buckets list in the AWS S3 console.<br>The name must be 3–63 characters in length, and can contain only lowercase letters, digits, periods (.), and hyphens (-). It must start and end with a letter or digit.</p>
     */
    public String getBucketName() {
        return this.BucketName;
    }

    /**
     * Set <p>Name of the AWS S3 bucket. You can view the bucket name in the Buckets list in the AWS S3 console.<br>The name must be 3–63 characters in length, and can contain only lowercase letters, digits, periods (.), and hyphens (-). It must start and end with a letter or digit.</p>
     * @param BucketName <p>Name of the AWS S3 bucket. You can view the bucket name in the Buckets list in the AWS S3 console.<br>The name must be 3–63 characters in length, and can contain only lowercase letters, digits, periods (.), and hyphens (-). It must start and end with a letter or digit.</p>
     */
    public void setBucketName(String BucketName) {
        this.BucketName = BucketName;
    }

    /**
     * Get <p>Directory path in the AWS S3 bucket where log files are stored. Use <code>/</code> as the separator to create multi-level directories. Relative path segments such as <code>./..</code> are not allowed. The total path length cannot exceed 1024 bytes.<br>If the directory path exists, it will be used directly. If it does not exist, it will be created automatically.<br>Directory names can contain only letters, digits, and <code>!-_.*&#39;()</code>.<br>Example: <code>eo-logs/l7-access-logs</code>.</p> 
     * @return Path <p>Directory path in the AWS S3 bucket where log files are stored. Use <code>/</code> as the separator to create multi-level directories. Relative path segments such as <code>./..</code> are not allowed. The total path length cannot exceed 1024 bytes.<br>If the directory path exists, it will be used directly. If it does not exist, it will be created automatically.<br>Directory names can contain only letters, digits, and <code>!-_.*&#39;()</code>.<br>Example: <code>eo-logs/l7-access-logs</code>.</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>Directory path in the AWS S3 bucket where log files are stored. Use <code>/</code> as the separator to create multi-level directories. Relative path segments such as <code>./..</code> are not allowed. The total path length cannot exceed 1024 bytes.<br>If the directory path exists, it will be used directly. If it does not exist, it will be created automatically.<br>Directory names can contain only letters, digits, and <code>!-_.*&#39;()</code>.<br>Example: <code>eo-logs/l7-access-logs</code>.</p>
     * @param Path <p>Directory path in the AWS S3 bucket where log files are stored. Use <code>/</code> as the separator to create multi-level directories. Relative path segments such as <code>./..</code> are not allowed. The total path length cannot exceed 1024 bytes.<br>If the directory path exists, it will be used directly. If it does not exist, it will be created automatically.<br>Directory names can contain only letters, digits, and <code>!-_.*&#39;()</code>.<br>Example: <code>eo-logs/l7-access-logs</code>.</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>ARN of the IAM role that authorizes EdgeOne to access the AWS S3 bucket.<br>You need to first create an IAM role in your AWS account that grants EdgeOne write permissions (for creation details, see <a href="https://www.tencentcloud.com/document/product/1552/96007?from_cn_redirect=1">Shipping to AWS S3</a>). After creation, you can view and copy the ARN of the role at the top of the role details page in the AWS IAM console.<br>Example: <code>arn:aws:iam::123456789012:role/eo-logs</code>.</p> 
     * @return RoleARN <p>ARN of the IAM role that authorizes EdgeOne to access the AWS S3 bucket.<br>You need to first create an IAM role in your AWS account that grants EdgeOne write permissions (for creation details, see <a href="https://www.tencentcloud.com/document/product/1552/96007?from_cn_redirect=1">Shipping to AWS S3</a>). After creation, you can view and copy the ARN of the role at the top of the role details page in the AWS IAM console.<br>Example: <code>arn:aws:iam::123456789012:role/eo-logs</code>.</p>
     */
    public String getRoleARN() {
        return this.RoleARN;
    }

    /**
     * Set <p>ARN of the IAM role that authorizes EdgeOne to access the AWS S3 bucket.<br>You need to first create an IAM role in your AWS account that grants EdgeOne write permissions (for creation details, see <a href="https://www.tencentcloud.com/document/product/1552/96007?from_cn_redirect=1">Shipping to AWS S3</a>). After creation, you can view and copy the ARN of the role at the top of the role details page in the AWS IAM console.<br>Example: <code>arn:aws:iam::123456789012:role/eo-logs</code>.</p>
     * @param RoleARN <p>ARN of the IAM role that authorizes EdgeOne to access the AWS S3 bucket.<br>You need to first create an IAM role in your AWS account that grants EdgeOne write permissions (for creation details, see <a href="https://www.tencentcloud.com/document/product/1552/96007?from_cn_redirect=1">Shipping to AWS S3</a>). After creation, you can view and copy the ARN of the role at the top of the role details page in the AWS IAM console.<br>Example: <code>arn:aws:iam::123456789012:role/eo-logs</code>.</p>
     */
    public void setRoleARN(String RoleARN) {
        this.RoleARN = RoleARN;
    }

    /**
     * Get <p>Data compression type. Valid values: <ul><li> gzip: gzip compression.</li></ul>If this parameter is not specified, compression is not enabled.</p> 
     * @return CompressType <p>Data compression type. Valid values: <ul><li> gzip: gzip compression.</li></ul>If this parameter is not specified, compression is not enabled.</p>
     */
    public String getCompressType() {
        return this.CompressType;
    }

    /**
     * Set <p>Data compression type. Valid values: <ul><li> gzip: gzip compression.</li></ul>If this parameter is not specified, compression is not enabled.</p>
     * @param CompressType <p>Data compression type. Valid values: <ul><li> gzip: gzip compression.</li></ul>If this parameter is not specified, compression is not enabled.</p>
     */
    public void setCompressType(String CompressType) {
        this.CompressType = CompressType;
    }

    public AWSS3() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AWSS3(AWSS3 source) {
        if (source.Endpoint != null) {
            this.Endpoint = new String(source.Endpoint);
        }
        if (source.BucketName != null) {
            this.BucketName = new String(source.BucketName);
        }
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.RoleARN != null) {
            this.RoleARN = new String(source.RoleARN);
        }
        if (source.CompressType != null) {
            this.CompressType = new String(source.CompressType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Endpoint", this.Endpoint);
        this.setParamSimple(map, prefix + "BucketName", this.BucketName);
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "RoleARN", this.RoleARN);
        this.setParamSimple(map, prefix + "CompressType", this.CompressType);

    }
}

