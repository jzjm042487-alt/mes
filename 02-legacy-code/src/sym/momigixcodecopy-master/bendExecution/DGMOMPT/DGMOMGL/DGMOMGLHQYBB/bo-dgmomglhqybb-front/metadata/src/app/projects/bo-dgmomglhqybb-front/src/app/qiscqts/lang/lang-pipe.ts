
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqybb-front/qiscqts/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"QueryScheme/query-scheme-1/79bbf9ed-3c1f-484a-ac8d-a6c38de646e4":"主键","QueryScheme/query-scheme-1/79bbf9ed-3c1f-484a-ac8d-a6c38de646e4/placeHolder":"","QueryScheme/query-scheme-1/b68d80c1-34a4-4050-a1ac-0a2ae0e33214":"版本","QueryScheme/query-scheme-1/b68d80c1-34a4-4050-a1ac-0a2ae0e33214/placeHolder":"","QueryScheme/query-scheme-1/cf0d3123-0b5f-4efd-8014-0d668ca63227":"出入库明细id","QueryScheme/query-scheme-1/cf0d3123-0b5f-4efd-8014-0d668ca63227/placeHolder":"","QueryScheme/query-scheme-1/9fc6bbb3-85c0-48fc-b133-72b2fc7436ab":"物料编码","QueryScheme/query-scheme-1/9fc6bbb3-85c0-48fc-b133-72b2fc7436ab/placeHolder":"","QueryScheme/query-scheme-1/d95de696-14f4-4cb5-af3d-2e3f10b16b21":"物料名称","QueryScheme/query-scheme-1/d95de696-14f4-4cb5-af3d-2e3f10b16b21/placeHolder":"","QueryScheme/query-scheme-1/bb5488c2-607e-4d62-a458-b9167158c939":"牌号","QueryScheme/query-scheme-1/bb5488c2-607e-4d62-a458-b9167158c939/placeHolder":"","QueryScheme/query-scheme-1/7b48f0ba-2252-486b-8426-2d23bc6502d2":"规格","QueryScheme/query-scheme-1/7b48f0ba-2252-486b-8426-2d23bc6502d2/placeHolder":"","QueryScheme/query-scheme-1/3f74cc48-6830-49b2-8d73-2cc68b322f62":"是否专用","QueryScheme/query-scheme-1/3f74cc48-6830-49b2-8d73-2cc68b322f62/placeHolder":"","QueryScheme/query-scheme-1/3f74cc48-6830-49b2-8d73-2cc68b322f62/control/enumValues/0":"否","QueryScheme/query-scheme-1/3f74cc48-6830-49b2-8d73-2cc68b322f62/control/enumValues/1":"是","QueryScheme/query-scheme-1/2d870d69-5f27-4d03-93df-d5b44d5b58fa":"单位","QueryScheme/query-scheme-1/2d870d69-5f27-4d03-93df-d5b44d5b58fa/placeHolder":"","QueryScheme/query-scheme-1/14342ca5-75ec-4f2b-9bed-c456d583efec":"可用库存","QueryScheme/query-scheme-1/14342ca5-75ec-4f2b-9bed-c456d583efec/placeHolder":"","QueryScheme/query-scheme-1/f98b1636-748e-4e4d-b0d1-4ca6797de699":"待出库数量","QueryScheme/query-scheme-1/f98b1636-748e-4e4d-b0d1-4ca6797de699/placeHolder":"","QueryScheme/query-scheme-1/341f637f-983e-47e1-a5bf-79d04423610f":"实物库存","QueryScheme/query-scheme-1/341f637f-983e-47e1-a5bf-79d04423610f/placeHolder":"","QueryScheme/query-scheme-1/44cf5553-0a8f-4b2f-bdb6-b763d328d710":"可领用库存","QueryScheme/query-scheme-1/44cf5553-0a8f-4b2f-bdb6-b763d328d710/placeHolder":"","QueryScheme/query-scheme-1/10ef3957-b214-4d74-8ca6-54933c8e2be8":"备用字段1","QueryScheme/query-scheme-1/10ef3957-b214-4d74-8ca6-54933c8e2be8/placeHolder":"","QueryScheme/query-scheme-1/e721d67c-4759-4250-968f-ee4e2284aa90":"备用字段2","QueryScheme/query-scheme-1/e721d67c-4759-4250-968f-ee4e2284aa90/placeHolder":"","QueryScheme/query-scheme-1/ca534229-ee38-466a-86ea-ef6f21880638":"备用字段3","QueryScheme/query-scheme-1/ca534229-ee38-466a-86ea-ef6f21880638/placeHolder":"","QueryScheme/query-scheme-1/54ab3d47-bbf5-4766-b2ae-642a235d220e":"备用字段4","QueryScheme/query-scheme-1/54ab3d47-bbf5-4766-b2ae-642a235d220e/placeHolder":"","QueryScheme/query-scheme-1/afae7855-2776-45df-8162-467a9f49c023":"备用字段5","QueryScheme/query-scheme-1/afae7855-2776-45df-8162-467a9f49c023/placeHolder":"","QueryScheme/query-scheme-1/bec7fb05-4029-441f-828e-3a93ee6448ab":"备用字段6","QueryScheme/query-scheme-1/bec7fb05-4029-441f-828e-3a93ee6448ab/placeHolder":"","QueryScheme/query-scheme-1/a5d8414a-7921-452e-bfac-ce32e3434f4d":"备用字段7","QueryScheme/query-scheme-1/a5d8414a-7921-452e-bfac-ce32e3434f4d/placeHolder":"","QueryScheme/query-scheme-1/9b0480a3-6fc5-4dee-b663-94fcfec7ec3e":"备用字段8","QueryScheme/query-scheme-1/9b0480a3-6fc5-4dee-b663-94fcfec7ec3e/placeHolder":"","QueryScheme/query-scheme-1/6ad7d3fa-c978-4818-a911-3488891b97a8":"备用字段9","QueryScheme/query-scheme-1/6ad7d3fa-c978-4818-a911-3488891b97a8/placeHolder":"","QueryScheme/query-scheme-1/35d4e29a-3df0-4cf5-9bd2-d6bd5f946c7c":"备用字段10","QueryScheme/query-scheme-1/35d4e29a-3df0-4cf5-9bd2-d6bd5f946c7c/placeHolder":"","QueryScheme/query-scheme-1/3012f3f4-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/3012f3f4-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/3012f3f4-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/3012f3f4-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/3012f3f4-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/3012f3f4-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/3012f3f4-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/3012f3f4-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/a3e1ca0b-8a36-48f4-83eb-1df611064978":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/a3e1ca0b-8a36-48f4-83eb-1df611064978/placeHolder":"","QueryScheme/query-scheme-1/733b3c14-59ae-4f5c-8ca9-9f40ceabaeb6":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/733b3c14-59ae-4f5c-8ca9-9f40ceabaeb6/placeHolder":"","QueryScheme/query-scheme-1/733b3c14-59ae-4f5c-8ca9-9f40ceabaeb6/control/enumValues/true":"true","QueryScheme/query-scheme-1/733b3c14-59ae-4f5c-8ca9-9f40ceabaeb6/control/enumValues/false":"false","QueryScheme/query-scheme-1/8516a0cd-9e72-4089-93b8-2c278e652048":"数据所属车间","QueryScheme/query-scheme-1/8516a0cd-9e72-4089-93b8-2c278e652048/placeHolder":"","QueryScheme/query-scheme-1/f990b703-8368-4675-a009-c1c9e052174e":"仓库id","QueryScheme/query-scheme-1/f990b703-8368-4675-a009-c1c9e052174e/placeHolder":"","QueryScheme/query-scheme-1/be7d8dd7-c0f7-4fa0-be35-481547619294":"仓库编码","QueryScheme/query-scheme-1/be7d8dd7-c0f7-4fa0-be35-481547619294/placeHolder":"","QueryScheme/query-scheme-1/b96951d9-7858-498b-82f5-110efe8c56a8":"仓库负责人","QueryScheme/query-scheme-1/b96951d9-7858-498b-82f5-110efe8c56a8/placeHolder":"","QueryScheme/query-scheme-1/51d78e90-6d71-44fb-8a82-6509c99a8785":"所属工厂","QueryScheme/query-scheme-1/51d78e90-6d71-44fb-8a82-6509c99a8785/placeHolder":"","QueryScheme/query-scheme-1/927b8e43-bbf5-44c7-b26d-0db3d279f4c0":"库区id","QueryScheme/query-scheme-1/927b8e43-bbf5-44c7-b26d-0db3d279f4c0/placeHolder":"","QueryScheme/query-scheme-1/fcf55aef-bec9-4221-a574-6e23709a6651":"库区编码","QueryScheme/query-scheme-1/fcf55aef-bec9-4221-a574-6e23709a6651/placeHolder":"","QueryScheme/query-scheme-1/4b0ca5cc-399c-4478-a222-95a6fbe3d378":"库区名称","QueryScheme/query-scheme-1/4b0ca5cc-399c-4478-a222-95a6fbe3d378/placeHolder":"","QueryScheme/query-scheme-1/0c5dc2bc-c01d-4784-87c5-9d3c1638afdb":"库区类型","QueryScheme/query-scheme-1/0c5dc2bc-c01d-4784-87c5-9d3c1638afdb/placeHolder":"","QueryScheme/query-scheme-1/0c5dc2bc-c01d-4784-87c5-9d3c1638afdb/control/enumValues/0":"普通存储","QueryScheme/query-scheme-1/0c5dc2bc-c01d-4784-87c5-9d3c1638afdb/control/enumValues/1":"烘焙存储","QueryScheme/query-scheme-1/0c5dc2bc-c01d-4784-87c5-9d3c1638afdb/control/enumValues/2":"在制品存储","QueryScheme/query-scheme-1/0c5dc2bc-c01d-4784-87c5-9d3c1638afdb/control/enumValues/3":"超期检修存储","QueryScheme/query-scheme-1/0c5dc2bc-c01d-4784-87c5-9d3c1638afdb/control/enumValues/4":"报废存储","QueryScheme/query-scheme-1/cc90cf0f-3662-484b-b794-ff9677b15c8e":"物料信息id","QueryScheme/query-scheme-1/cc90cf0f-3662-484b-b794-ff9677b15c8e/placeHolder":"","QueryScheme/query-scheme-1/63a598ef-0074-4e71-ba4c-ff0afe97ffb8":"有效期","QueryScheme/query-scheme-1/63a598ef-0074-4e71-ba4c-ff0afe97ffb8/placeHolder":"","QueryScheme/query-scheme-1/b8115420-c02f-4de6-a1d6-35221a38b34c":"单位","QueryScheme/query-scheme-1/b8115420-c02f-4de6-a1d6-35221a38b34c/placeHolder":"","QueryScheme/query-scheme-1/d9b15606-348e-4793-a032-84994a52511a":"数量","QueryScheme/query-scheme-1/d9b15606-348e-4793-a032-84994a52511a/placeHolder":"","QueryScheme/query-scheme-1/ad581873-60a4-4fd7-a011-9fb2469c6779":"超期时间","QueryScheme/query-scheme-1/ad581873-60a4-4fd7-a011-9fb2469c6779/placeHolder":"","QueryScheme/query-scheme-1/ec2874d2-9a4e-436f-9e6c-afff6c6d8069":"工号","QueryScheme/query-scheme-1/ec2874d2-9a4e-436f-9e6c-afff6c6d8069/placeHolder":"","QueryScheme/query-scheme-1/06f1ec04-4512-449c-9685-415b2d31bcda":"检验编码","QueryScheme/query-scheme-1/06f1ec04-4512-449c-9685-415b2d31bcda/placeHolder":"","QueryScheme/query-scheme-1/992edbc9-f36c-490d-9b00-44d4052ff997":"发放时间","QueryScheme/query-scheme-1/992edbc9-f36c-490d-9b00-44d4052ff997/placeHolder":"","QueryScheme/query-scheme-1/ce7c241f-0637-435c-b3cf-cb3138ea9e85":"库存上限","QueryScheme/query-scheme-1/ce7c241f-0637-435c-b3cf-cb3138ea9e85/placeHolder":"","QueryScheme/query-scheme-1/27ab5bf3-bf74-4917-a04c-bafdc5a9ba61":"库存下限","QueryScheme/query-scheme-1/27ab5bf3-bf74-4917-a04c-bafdc5a9ba61/placeHolder":"","QueryScheme/query-scheme-1/5be89651-ff5d-4374-a50a-3df8aa6dde9a":"标准烘焙时间","QueryScheme/query-scheme-1/5be89651-ff5d-4374-a50a-3df8aa6dde9a/placeHolder":"","QueryScheme/query-scheme-1/e68a9e51-dfcb-4239-98f7-517cfdc4bc64":"烘焙时间上限","QueryScheme/query-scheme-1/e68a9e51-dfcb-4239-98f7-517cfdc4bc64/placeHolder":"","QueryScheme/query-scheme-1/c3a0242e-56ea-40f2-ad56-e266c71eb27f":"烘焙时间下限","QueryScheme/query-scheme-1/c3a0242e-56ea-40f2-ad56-e266c71eb27f/placeHolder":"","QueryScheme/query-scheme-1/d508e70f-4feb-4dfa-857d-1395b52087e1":"标准烘焙温度","QueryScheme/query-scheme-1/d508e70f-4feb-4dfa-857d-1395b52087e1/placeHolder":"","QueryScheme/query-scheme-1/7671d978-6c25-4a8e-87cf-74a2e6b1705e":"烘焙温度上限","QueryScheme/query-scheme-1/7671d978-6c25-4a8e-87cf-74a2e6b1705e/placeHolder":"","QueryScheme/query-scheme-1/a4e21d82-dcae-424d-b91d-ffadf3b2d458":"烘焙温度下限","QueryScheme/query-scheme-1/a4e21d82-dcae-424d-b91d-ffadf3b2d458/placeHolder":"","QueryScheme/query-scheme-1/20867571-f8a9-4f42-842d-fc8e48b5823e":"常规最大烘焙次数","QueryScheme/query-scheme-1/20867571-f8a9-4f42-842d-fc8e48b5823e/placeHolder":"","QueryScheme/query-scheme-1/d87ca976-5203-40bf-a214-83480e687a09":"是否核电","QueryScheme/query-scheme-1/d87ca976-5203-40bf-a214-83480e687a09/placeHolder":"","QueryScheme/query-scheme-1/d87ca976-5203-40bf-a214-83480e687a09/control/enumValues/0":"否","QueryScheme/query-scheme-1/d87ca976-5203-40bf-a214-83480e687a09/control/enumValues/1":"是","QueryScheme/query-scheme-1/67ccbc80-1dee-471c-b019-76d12491c43a":"核电最大烘焙次数","QueryScheme/query-scheme-1/67ccbc80-1dee-471c-b019-76d12491c43a/placeHolder":"","QueryScheme/query-scheme-1/02a146eb-3584-4c77-8940-ffbab4ee142e":"出库时长限制","QueryScheme/query-scheme-1/02a146eb-3584-4c77-8940-ffbab4ee142e/placeHolder":"","QueryScheme/query-scheme-1/54ef321a-870a-4252-a717-7f7c2fd0eaae":"是否专用","QueryScheme/query-scheme-1/54ef321a-870a-4252-a717-7f7c2fd0eaae/placeHolder":"","QueryScheme/query-scheme-1/54ef321a-870a-4252-a717-7f7c2fd0eaae/control/enumValues/0":"否","QueryScheme/query-scheme-1/54ef321a-870a-4252-a717-7f7c2fd0eaae/control/enumValues/1":"是","QueryScheme/query-scheme-1/8b5b88a3-097c-4876-86df-ff20ca71c498":"货位id","QueryScheme/query-scheme-1/8b5b88a3-097c-4876-86df-ff20ca71c498/placeHolder":"","QueryScheme/query-scheme-1/403bf76b-b5aa-472d-8efb-b339568add59":"货位","QueryScheme/query-scheme-1/403bf76b-b5aa-472d-8efb-b339568add59/placeHolder":"","QueryScheme/query-scheme-1/133e5e99-1333-476b-92ec-d1c848794440":"开始烘焙时间","QueryScheme/query-scheme-1/133e5e99-1333-476b-92ec-d1c848794440/placeHolder":"","QueryScheme/query-scheme-1/c08b1c9b-f4de-4dd2-9def-72576cbc629b":"完成烘焙时间","QueryScheme/query-scheme-1/c08b1c9b-f4de-4dd2-9def-72576cbc629b/placeHolder":"","QueryScheme/query-scheme-1/5864f435-c0a0-44c0-a983-1b5f102ba141":"有效期","QueryScheme/query-scheme-1/5864f435-c0a0-44c0-a983-1b5f102ba141/placeHolder":"","QueryScheme/query-scheme-1/a83c0638-79d7-4a34-a009-f06068f5722e":"实际最低温度","QueryScheme/query-scheme-1/a83c0638-79d7-4a34-a009-f06068f5722e/placeHolder":"","QueryScheme/query-scheme-1/b7b2dfa7-fc5c-48a1-8b66-a392e7520e06":"实际最高温度","QueryScheme/query-scheme-1/b7b2dfa7-fc5c-48a1-8b66-a392e7520e06/placeHolder":"","QueryScheme/query-scheme-1/b757f627-4917-49e9-9fb0-37c08e6fef30":"达到温度时间","QueryScheme/query-scheme-1/b757f627-4917-49e9-9fb0-37c08e6fef30/placeHolder":"","QueryScheme/query-scheme-1/9d45cc27-aaac-40f0-8236-10f21653fe87":"烘焙次数","QueryScheme/query-scheme-1/9d45cc27-aaac-40f0-8236-10f21653fe87/placeHolder":"","QueryScheme/query-scheme-1/4e387131-20fa-451c-9533-bb5191c5a33c":"是否可下发","QueryScheme/query-scheme-1/4e387131-20fa-451c-9533-bb5191c5a33c/placeHolder":"","QueryScheme/query-scheme-1/4e387131-20fa-451c-9533-bb5191c5a33c/control/enumValues/0":"否","QueryScheme/query-scheme-1/4e387131-20fa-451c-9533-bb5191c5a33c/control/enumValues/1":"是","QueryScheme/query-scheme-1/fb250197-a0f7-459a-97af-151602379315":"工号","QueryScheme/query-scheme-1/fb250197-a0f7-459a-97af-151602379315/placeHolder":"","QueryScheme/query-scheme-1/98ccff9c-2e01-44e8-8735-cf6417f02dbb":"部件图号","QueryScheme/query-scheme-1/98ccff9c-2e01-44e8-8735-cf6417f02dbb/placeHolder":"","QueryScheme/query-scheme-1/3a917f6c-d2d6-4930-b3c5-4ddd5a37b147":"是否专用","QueryScheme/query-scheme-1/3a917f6c-d2d6-4930-b3c5-4ddd5a37b147/placeHolder":"","QueryScheme/query-scheme-1/3a917f6c-d2d6-4930-b3c5-4ddd5a37b147/control/enumValues/0":"否","QueryScheme/query-scheme-1/3a917f6c-d2d6-4930-b3c5-4ddd5a37b147/control/enumValues/1":"是","momAvailableStock_14342ca5_hrwg":"可用库存","momOutBoundQuantity_f98b1636_vqwd":"待出库数量","momPhysicallnventory_341f637f_p9fy":"实物库存","momCollectibleQuantity_44cf5553_xr84":"可领用库存","momBakingCount_9d45cc27_q68y":"烘焙次数","momIsGrant_4e387131_oa3s":"是否可下发","GridField/momIsGrant_4e387131_oa3s/enumData/0":"否","GridField/momIsGrant_4e387131_oa3s/enumData/1":"是","momJobNumber_fb250197_mwjx":"工号","momPartNo_98ccff9c_j9in":"部件图号","momIsSpecialUse_3a917f6c_an2d":"是否专用","GridField/momIsSpecialUse_3a917f6c_an2d/enumData/0":"否","GridField/momIsSpecialUse_3a917f6c_an2d/enumData/1":"是","momUpdateTime_8aab43e4_9yej":"更新时间","momPhysicallnventory_341f637f_3kxw":"实物库存","momCreateEdit_LastChangedOn_3012f3f4_vz7a":"更新时间","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/4825534c-00b1-44bc-8d94-19f744f34a99":"物料编码","QueryScheme/query-scheme-1/4825534c-00b1-44bc-8d94-19f744f34a99/placeHolder":"","QueryScheme/query-scheme-1/72523a75-ffe4-4043-a169-2995daf5cbeb":"物料名称","QueryScheme/query-scheme-1/72523a75-ffe4-4043-a169-2995daf5cbeb/placeHolder":"","QueryScheme/query-scheme-1/8a886b6e-4b62-4b2e-b5db-3812726f5ed5":"规格","QueryScheme/query-scheme-1/8a886b6e-4b62-4b2e-b5db-3812726f5ed5/placeHolder":"","QueryScheme/query-scheme-1/2aae92ff-7dc0-4f1b-848c-c93f66b75843":"牌号","QueryScheme/query-scheme-1/2aae92ff-7dc0-4f1b-848c-c93f66b75843/placeHolder":"","QueryScheme/query-scheme-1/d0562b83-a464-44e0-bbd5-75ef78ee0b5f":"检验编码","QueryScheme/query-scheme-1/d0562b83-a464-44e0-bbd5-75ef78ee0b5f/placeHolder":"","QueryScheme/query-scheme-1/b6265993-ed95-4021-bb99-5e54723bc345":"仓库名称","QueryScheme/query-scheme-1/b6265993-ed95-4021-bb99-5e54723bc345/placeHolder":"","QueryScheme/query-scheme-1/b0ad2dfa-f479-49ca-9f46-c5c03cf00e62":"超期标识","QueryScheme/query-scheme-1/b0ad2dfa-f479-49ca-9f46-c5c03cf00e62/placeHolder":"","QueryScheme/query-scheme-1/b0ad2dfa-f479-49ca-9f46-c5c03cf00e62/control/enumValues/0":"未处理","QueryScheme/query-scheme-1/b0ad2dfa-f479-49ca-9f46-c5c03cf00e62/control/enumValues/1":"已处理","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"QIS超期推送记录","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momWarehouseId_MomWarehouse_MomWarehouseName_b6265993_fn3g":"仓库名称","momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_4b0ca5cc_nbrp":"库区名称","momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_403bf76b_afqh":"货位","momMaterialId_MomMaterialId_MomMaterialName_72523a75_aeuk":"物料名称","momMaterialId_MomMaterialId_MomMaterialCode_4825534c_o25x":"物料编码","momMaterialId_MomMaterialId_MomSpecifications_8a886b6e_uweg":"规格","momMaterialId_MomMaterialId_MomMark_2aae92ff_q5az":"牌号","momInspectionCode_d0562b83_bgbq":"检验编码","momPeriodValidity_5864f435_zgoc":"有效期","momOverdueIdentification_b0ad2dfa_3sq2":"超期标识","GridField/momOverdueIdentification_b0ad2dfa_3sq2/enumData/0":"未处理","GridField/momOverdueIdentification_b0ad2dfa_3sq2/enumData/1":"已处理","momOverdueDays_4911edb6_vioz":"超期天数","momCreateEdit_LastChangedOn_3012f3f4_u2qs":"更新时间"}};

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string) {
      
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }
}
@Pipe({ name: 'safeHtml' })
export class SafeHtmlPipe implements PipeTransform {
  constructor(private sanitizer: DomSanitizer) { }
  transform(url) {
    if (!url) {
      url = "";
    }
    return this.sanitizer.bypassSecurityTrustResourceUrl(url);
  }
}
@Injectable()
export class LangService {
  constructor(private translate: TranslateService) { }
  transform(key: string, langCode: string, defaultValue?: string) {
    
    const translateValue = this.translate.instant(key);
    if (translateValue == "JitI18nDefaultValue") {
      return defaultValue ? defaultValue : "";
    }

    return translateValue;
  }

  getCurrentLanguage() {
    return this.translate.currentLang;
  }

}

@Injectable()
export class TranslateResolveService implements Resolve<any>{

  constructor(private translate: TranslateService, private http: HttpClient) {
    translate.defaultLang = 'zh-CHS';
    translate.setTranslation('zh-CHS', lang['zh-CHS']);
  }

  resolve(route: ActivatedRouteSnapshot, state: RouterStateSnapshot): Observable<any> {
    let langCode = localStorage.getItem('languageCode');
    if (!langCode) {
      langCode = "zh-CHS";
    }
    if (langCode == "zh-CHS" || (this.translate.defaultLang === langCode && this.translate.currentLoader == createTranslateLoader(this.http,null))) {
      this.translate.setTranslation('zh-CHS', lang['zh-CHS']);
      return of(this.translate[langCode]);
    } else {
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqybb-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "qiscqts/" + langCode + ".json";
          data.forEach((item) => {
            if (item.category == "i18n" && item.key == versionKey) {
              currentVersion = item.value;
            }
          });
        }

        this.translate.defaultLang = langCode;
        this.translate.currentLang = langCode;
        this.translate.currentLoader = createTranslateLoader(this.http, currentVersion);

    let tran = this.translate.getTranslation(langCode).pipe(catchError(err => {
      console.error("read resource file failed,please check!!! "+ err);
      return of(err);
    }));
    return tran;
      }));
      return httpOb;
    }
  }
}
