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

public class S3 extends AbstractModel {

    /**
    * URL that does not include the bucket name or path, for example: `https://storage.googleapis.com`, `https://s3.ap-northeast-2.amazonaws.com`, `https://cos.ap-nanjing.myqcloud.com`.
    */
    @SerializedName("Endpoint")
    @Expose
    private String Endpoint;

    /**
    * Region where the bucket resides, for example: `ap-northeast-2`.
    */
    @SerializedName("Region")
    @Expose
    private String Region;

    /**
    * Bucket name and log storage directory, for example: `your_bucket_name/EO-logs/`. If the directory does not exist in the bucket, it will be created automatically.
    */
    @SerializedName("Bucket")
    @Expose
    private String Bucket;

    /**
    * Access Key ID used to access the bucket.
    */
    @SerializedName("AccessId")
    @Expose
    private String AccessId;

    /**
    * secret key used to access the bucket.
    */
    @SerializedName("AccessKey")
    @Expose
    private String AccessKey;

    /**
    * Data compression type. Valid values: <li> gzip: gzip compression.</li>If this parameter is not specified, compression is not enabled.
    */
    @SerializedName("CompressType")
    @Expose
    private String CompressType;

    /**
     * Get URL that does not include the bucket name or path, for example: `https://storage.googleapis.com`, `https://s3.ap-northeast-2.amazonaws.com`, `https://cos.ap-nanjing.myqcloud.com`. 
     * @return Endpoint URL that does not include the bucket name or path, for example: `https://storage.googleapis.com`, `https://s3.ap-northeast-2.amazonaws.com`, `https://cos.ap-nanjing.myqcloud.com`.
     */
    public String getEndpoint() {
        return this.Endpoint;
    }

    /**
     * Set URL that does not include the bucket name or path, for example: `https://storage.googleapis.com`, `https://s3.ap-northeast-2.amazonaws.com`, `https://cos.ap-nanjing.myqcloud.com`.
     * @param Endpoint URL that does not include the bucket name or path, for example: `https://storage.googleapis.com`, `https://s3.ap-northeast-2.amazonaws.com`, `https://cos.ap-nanjing.myqcloud.com`.
     */
    public void setEndpoint(String Endpoint) {
        this.Endpoint = Endpoint;
    }

    /**
     * Get Region where the bucket resides, for example: `ap-northeast-2`. 
     * @return Region Region where the bucket resides, for example: `ap-northeast-2`.
     */
    public String getRegion() {
        return this.Region;
    }

    /**
     * Set Region where the bucket resides, for example: `ap-northeast-2`.
     * @param Region Region where the bucket resides, for example: `ap-northeast-2`.
     */
    public void setRegion(String Region) {
        this.Region = Region;
    }

    /**
     * Get Bucket name and log storage directory, for example: `your_bucket_name/EO-logs/`. If the directory does not exist in the bucket, it will be created automatically. 
     * @return Bucket Bucket name and log storage directory, for example: `your_bucket_name/EO-logs/`. If the directory does not exist in the bucket, it will be created automatically.
     */
    public String getBucket() {
        return this.Bucket;
    }

    /**
     * Set Bucket name and log storage directory, for example: `your_bucket_name/EO-logs/`. If the directory does not exist in the bucket, it will be created automatically.
     * @param Bucket Bucket name and log storage directory, for example: `your_bucket_name/EO-logs/`. If the directory does not exist in the bucket, it will be created automatically.
     */
    public void setBucket(String Bucket) {
        this.Bucket = Bucket;
    }

    /**
     * Get Access Key ID used to access the bucket. 
     * @return AccessId Access Key ID used to access the bucket.
     */
    public String getAccessId() {
        return this.AccessId;
    }

    /**
     * Set Access Key ID used to access the bucket.
     * @param AccessId Access Key ID used to access the bucket.
     */
    public void setAccessId(String AccessId) {
        this.AccessId = AccessId;
    }

    /**
     * Get secret key used to access the bucket. 
     * @return AccessKey secret key used to access the bucket.
     */
    public String getAccessKey() {
        return this.AccessKey;
    }

    /**
     * Set secret key used to access the bucket.
     * @param AccessKey secret key used to access the bucket.
     */
    public void setAccessKey(String AccessKey) {
        this.AccessKey = AccessKey;
    }

    /**
     * Get Data compression type. Valid values: <li> gzip: gzip compression.</li>If this parameter is not specified, compression is not enabled. 
     * @return CompressType Data compression type. Valid values: <li> gzip: gzip compression.</li>If this parameter is not specified, compression is not enabled.
     */
    public String getCompressType() {
        return this.CompressType;
    }

    /**
     * Set Data compression type. Valid values: <li> gzip: gzip compression.</li>If this parameter is not specified, compression is not enabled.
     * @param CompressType Data compression type. Valid values: <li> gzip: gzip compression.</li>If this parameter is not specified, compression is not enabled.
     */
    public void setCompressType(String CompressType) {
        this.CompressType = CompressType;
    }

    public S3() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public S3(S3 source) {
        if (source.Endpoint != null) {
            this.Endpoint = new String(source.Endpoint);
        }
        if (source.Region != null) {
            this.Region = new String(source.Region);
        }
        if (source.Bucket != null) {
            this.Bucket = new String(source.Bucket);
        }
        if (source.AccessId != null) {
            this.AccessId = new String(source.AccessId);
        }
        if (source.AccessKey != null) {
            this.AccessKey = new String(source.AccessKey);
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
        this.setParamSimple(map, prefix + "Region", this.Region);
        this.setParamSimple(map, prefix + "Bucket", this.Bucket);
        this.setParamSimple(map, prefix + "AccessId", this.AccessId);
        this.setParamSimple(map, prefix + "AccessKey", this.AccessKey);
        this.setParamSimple(map, prefix + "CompressType", this.CompressType);

    }
}

