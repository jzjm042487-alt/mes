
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqybb-front/locationinventory/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momAvailableStock_e519cd6e_8agd":"可用库存","momOutBoundQuantity_5a3787fe_p7h5":"待出库数量","momCollectibleQuantity_af292a2d_7e0j":"可领用库存","QueryScheme/query-scheme-1/e519cd6e-1697-49ab-9c33-00aaa7666692":"可用库存","QueryScheme/query-scheme-1/e519cd6e-1697-49ab-9c33-00aaa7666692/placeHolder":"","QueryScheme/query-scheme-1/5a3787fe-17b7-421b-aba2-d961cc68457b":"待出库数量","QueryScheme/query-scheme-1/5a3787fe-17b7-421b-aba2-d961cc68457b/placeHolder":"","QueryScheme/query-scheme-1/2a9dd640-8c96-438c-9241-7c70f27aeae7":"实物库存","QueryScheme/query-scheme-1/2a9dd640-8c96-438c-9241-7c70f27aeae7/placeHolder":"","QueryScheme/query-scheme-1/af292a2d-576a-4401-a9bf-1c069da31a63":"可领用库存","QueryScheme/query-scheme-1/af292a2d-576a-4401-a9bf-1c069da31a63/placeHolder":"","momPhysicallnventory_2a9dd640_x4l6":"实物库存","momMaterialId_MomMaterialId_MomInspectionCode_9510176a_emrb":"检验编码","momMaterialId_MomMaterialId_MomPeriodValidity_be737584_sh3s":"有效期","QueryScheme/query-scheme-1/b84de840-2c14-4cdd-9ef7-59c9697a94e1":"物料编码","QueryScheme/query-scheme-1/b84de840-2c14-4cdd-9ef7-59c9697a94e1/placeHolder":"","QueryScheme/query-scheme-1/01f04471-80f7-4210-b93f-e835f2bf8c7c":"物料名称","QueryScheme/query-scheme-1/01f04471-80f7-4210-b93f-e835f2bf8c7c/placeHolder":"","QueryScheme/query-scheme-1/1934758e-cec2-45da-b1a9-b255243cce17":"规格","QueryScheme/query-scheme-1/1934758e-cec2-45da-b1a9-b255243cce17/placeHolder":"","QueryScheme/query-scheme-1/f4118a74-3d45-4145-9535-edb405ba5cc4":"牌号","QueryScheme/query-scheme-1/f4118a74-3d45-4145-9535-edb405ba5cc4/placeHolder":"","QueryScheme/query-scheme-1/be737584-66ca-4070-9489-7a41f122dd68":"有效期","QueryScheme/query-scheme-1/be737584-66ca-4070-9489-7a41f122dd68/placeHolder":"","QueryScheme/query-scheme-1/abb41a22-9eca-42f5-becd-6ae8237a74bd":"单位","QueryScheme/query-scheme-1/abb41a22-9eca-42f5-becd-6ae8237a74bd/placeHolder":"","QueryScheme/query-scheme-1/4f0be94e-92e8-48c6-b858-190b502151cc":"数量","QueryScheme/query-scheme-1/4f0be94e-92e8-48c6-b858-190b502151cc/placeHolder":"","QueryScheme/query-scheme-1/b3698ef5-9b4a-47f8-82d7-c2e967cb7b6d":"超期时间","QueryScheme/query-scheme-1/b3698ef5-9b4a-47f8-82d7-c2e967cb7b6d/placeHolder":"","QueryScheme/query-scheme-1/05dc8e96-8da3-4c4c-bcfc-4393a9c55fed":"工号","QueryScheme/query-scheme-1/05dc8e96-8da3-4c4c-bcfc-4393a9c55fed/placeHolder":"","QueryScheme/query-scheme-1/9510176a-86f4-4045-850c-9b7532f50710":"检验编码","QueryScheme/query-scheme-1/9510176a-86f4-4045-850c-9b7532f50710/placeHolder":"","QueryScheme/query-scheme-1/4c8e1281-85ab-4ea7-80c1-cd08470da6c1":"发放时间","QueryScheme/query-scheme-1/4c8e1281-85ab-4ea7-80c1-cd08470da6c1/placeHolder":"","QueryScheme/query-scheme-1/e8ad4651-9c14-420f-bdb9-87b638ab544f":"库存上限","QueryScheme/query-scheme-1/e8ad4651-9c14-420f-bdb9-87b638ab544f/placeHolder":"","QueryScheme/query-scheme-1/3d3b8707-94a6-493d-82dd-0f231b2863a4":"库存下限","QueryScheme/query-scheme-1/3d3b8707-94a6-493d-82dd-0f231b2863a4/placeHolder":"","QueryScheme/query-scheme-1/cfe37401-7267-467d-9738-0a9082c5d331":"标准烘焙时间","QueryScheme/query-scheme-1/cfe37401-7267-467d-9738-0a9082c5d331/placeHolder":"","QueryScheme/query-scheme-1/76c96585-916b-4a1c-a6be-705eff46f0b7":"烘焙时间上限","QueryScheme/query-scheme-1/76c96585-916b-4a1c-a6be-705eff46f0b7/placeHolder":"","QueryScheme/query-scheme-1/319275c0-9ed1-429d-a5aa-7bb72fe840b2":"烘焙时间下限","QueryScheme/query-scheme-1/319275c0-9ed1-429d-a5aa-7bb72fe840b2/placeHolder":"","QueryScheme/query-scheme-1/4ba55072-50f3-41da-aaa8-a5eb3c19b037":"标准烘焙温度","QueryScheme/query-scheme-1/4ba55072-50f3-41da-aaa8-a5eb3c19b037/placeHolder":"","QueryScheme/query-scheme-1/b45e0fb0-7495-40e0-9189-770d9e2873a6":"烘焙温度上限","QueryScheme/query-scheme-1/b45e0fb0-7495-40e0-9189-770d9e2873a6/placeHolder":"","QueryScheme/query-scheme-1/8cbec2ab-f6bc-4b4a-8183-481b7a9095d5":"烘焙温度下限","QueryScheme/query-scheme-1/8cbec2ab-f6bc-4b4a-8183-481b7a9095d5/placeHolder":"","QueryScheme/query-scheme-1/60b5319e-f042-4f17-a76e-20211bac1eb0":"常规最大烘焙次数","QueryScheme/query-scheme-1/60b5319e-f042-4f17-a76e-20211bac1eb0/placeHolder":"","QueryScheme/query-scheme-1/38f4b83d-4884-47ff-bb01-4ce969403ae6":"是否核电","QueryScheme/query-scheme-1/38f4b83d-4884-47ff-bb01-4ce969403ae6/placeHolder":"","QueryScheme/query-scheme-1/38f4b83d-4884-47ff-bb01-4ce969403ae6/control/enumValues/0":"否","QueryScheme/query-scheme-1/38f4b83d-4884-47ff-bb01-4ce969403ae6/control/enumValues/1":"是","QueryScheme/query-scheme-1/52a27e83-22b7-4a10-8733-bc53fc3ff1db":"核电最大烘焙次数","QueryScheme/query-scheme-1/52a27e83-22b7-4a10-8733-bc53fc3ff1db/placeHolder":"","QueryScheme/query-scheme-1/343ec8d9-e2cc-4d05-86a7-f3007e807183":"出库时长限制","QueryScheme/query-scheme-1/343ec8d9-e2cc-4d05-86a7-f3007e807183/placeHolder":"","QueryScheme/query-scheme-1/c1a32ca3-bc86-43a4-84e0-66e2f36ac1a6":"是否专用","QueryScheme/query-scheme-1/c1a32ca3-bc86-43a4-84e0-66e2f36ac1a6/placeHolder":"","QueryScheme/query-scheme-1/c1a32ca3-bc86-43a4-84e0-66e2f36ac1a6/control/enumValues/0":"否","QueryScheme/query-scheme-1/c1a32ca3-bc86-43a4-84e0-66e2f36ac1a6/control/enumValues/1":"是","momMaterialId_MomMaterialId_MomMaterialName_01f04471_udlq":"物料名称","momMaterialId_MomMaterialId_MomMaterialCode_b84de840_co1x":"物料编码","momMaterialId_MomMaterialId_MomSpecifications_1934758e_r7fk":"规格","momMaterialId_MomMaterialId_MomMark_f4118a74_rwyw":"牌号","momMaterialId_MomMaterialId_MomIsSpecialUse_c1a32ca3_jblx":"是否专用","GridField/momMaterialId_MomMaterialId_MomIsSpecialUse_c1a32ca3_jblx/enumData/0":"否","GridField/momMaterialId_MomMaterialId_MomIsSpecialUse_c1a32ca3_jblx/enumData/1":"是","momMaterialId_MomMaterialId_MomUnit_abb41a22_qdig":"单位","momMaterialId_MomMaterialId_MomIsSpecialUse_39d63741_hhi5":"是否专用","GridField/momMaterialId_MomMaterialId_MomIsSpecialUse_39d63741_hhi5/enumData/0":"否","GridField/momMaterialId_MomMaterialId_MomIsSpecialUse_39d63741_hhi5/enumData/1":"是","QueryScheme/query-scheme-1/c0bd5502-514b-4c23-9a31-1603b8897c5f":"库区编码","QueryScheme/query-scheme-1/c0bd5502-514b-4c23-9a31-1603b8897c5f/placeHolder":"","QueryScheme/query-scheme-1/91530114-3e2c-4b66-a4df-5c736cee2098":"库区名称","QueryScheme/query-scheme-1/91530114-3e2c-4b66-a4df-5c736cee2098/placeHolder":"","QueryScheme/query-scheme-1/bbdc3258-1fb1-49c5-9d46-0c0ebba00f28":"库区类型","QueryScheme/query-scheme-1/bbdc3258-1fb1-49c5-9d46-0c0ebba00f28/placeHolder":"","QueryScheme/query-scheme-1/bbdc3258-1fb1-49c5-9d46-0c0ebba00f28/control/enumValues/0":"普通存储","QueryScheme/query-scheme-1/bbdc3258-1fb1-49c5-9d46-0c0ebba00f28/control/enumValues/1":"烘焙存储","QueryScheme/query-scheme-1/bbdc3258-1fb1-49c5-9d46-0c0ebba00f28/control/enumValues/2":"在制品存储","QueryScheme/query-scheme-1/bbdc3258-1fb1-49c5-9d46-0c0ebba00f28/control/enumValues/3":"超期检修存储","momReservoirAreaId_MomReservoirArea_MomReservoirAreaName_91530114_4qom":"库区名称","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/d105c964-a117-4897-9fbd-e977d9ef59f9":"主键","QueryScheme/query-scheme-1/d105c964-a117-4897-9fbd-e977d9ef59f9/placeHolder":"","QueryScheme/query-scheme-1/1fa8d9f1-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/1fa8d9f1-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/1fa8d9f1-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/1fa8d9f1-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/1fa8d9f1-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/1fa8d9f1-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/1fa8d9f1-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/1fa8d9f1-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/a2096715-5091-4b1c-b0df-fcd1d3aa6f89":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/a2096715-5091-4b1c-b0df-fcd1d3aa6f89/placeHolder":"","QueryScheme/query-scheme-1/4ad8a3dc-2360-45c2-b6d4-3c8a08123e61":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/4ad8a3dc-2360-45c2-b6d4-3c8a08123e61/placeHolder":"","QueryScheme/query-scheme-1/4ad8a3dc-2360-45c2-b6d4-3c8a08123e61/control/enumValues/true":"true","QueryScheme/query-scheme-1/4ad8a3dc-2360-45c2-b6d4-3c8a08123e61/control/enumValues/false":"false","QueryScheme/query-scheme-1/420cb852-4799-4aac-aab4-e4d7a88e2d53":"数据所属车间","QueryScheme/query-scheme-1/420cb852-4799-4aac-aab4-e4d7a88e2d53/placeHolder":"","QueryScheme/query-scheme-1/f990b703-8368-4675-a009-c1c9e052174e":"仓库id","QueryScheme/query-scheme-1/f990b703-8368-4675-a009-c1c9e052174e/placeHolder":"","QueryScheme/query-scheme-1/b0699108-6dbc-4359-afcd-b3411c75276e":"仓库名称","QueryScheme/query-scheme-1/b0699108-6dbc-4359-afcd-b3411c75276e/placeHolder":"","QueryScheme/query-scheme-1/f9b26150-5819-434d-8bc7-991a4b3f2d54":"仓库编码","QueryScheme/query-scheme-1/f9b26150-5819-434d-8bc7-991a4b3f2d54/placeHolder":"","QueryScheme/query-scheme-1/7910d2a7-c50f-41c3-b61d-c2753e3816fe":"仓库负责人","QueryScheme/query-scheme-1/7910d2a7-c50f-41c3-b61d-c2753e3816fe/placeHolder":"","QueryScheme/query-scheme-1/f2ea1ff6-b18a-41b0-a9d5-a04fde4dca31":"所属工厂","QueryScheme/query-scheme-1/f2ea1ff6-b18a-41b0-a9d5-a04fde4dca31/placeHolder":"","QueryScheme/query-scheme-1/927b8e43-bbf5-44c7-b26d-0db3d279f4c0":"库区id","QueryScheme/query-scheme-1/927b8e43-bbf5-44c7-b26d-0db3d279f4c0/placeHolder":"","QueryScheme/query-scheme-1/cc90cf0f-3662-484b-b794-ff9677b15c8e":"物料信息id","QueryScheme/query-scheme-1/cc90cf0f-3662-484b-b794-ff9677b15c8e/placeHolder":"","QueryScheme/query-scheme-1/8b5b88a3-097c-4876-86df-ff20ca71c498":"货位id","QueryScheme/query-scheme-1/8b5b88a3-097c-4876-86df-ff20ca71c498/placeHolder":"","QueryScheme/query-scheme-1/531cb7d0-4d6e-4f79-89d8-0a0f45ad1602":"货位","QueryScheme/query-scheme-1/531cb7d0-4d6e-4f79-89d8-0a0f45ad1602/placeHolder":"","QueryScheme/query-scheme-1/8eea22e7-1615-4e5a-9e79-ad63d4cda56a":"检验编码","QueryScheme/query-scheme-1/8eea22e7-1615-4e5a-9e79-ad63d4cda56a/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"货位库存","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momWarehouseId_MomWarehouse_MomWarehouseName_b0699108_o3de":"仓库名称","momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_d420421b_03q2":"库区名称","momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_531cb7d0_vvso":"货位","momPhysicallnventory_883c0c27_21a6":"实物库存","momMaterialId_MomMaterialId_MomMaterialName_44290fe5_j7jl":"物料名称","momMaterialId_MomMaterialId_MomMaterialCode_b7df1ffe_dgv3":"物料编码","momMaterialId_MomMaterialId_MomSpecifications_9bdb8074_fbgn":"规格","momMaterialId_MomMaterialId_MomMark_8b2bfbe2_fuvt":"牌号","momMaterialId_MomMaterialId_MomUnit_397151cf_1mqj":"单位","momPeriodValidity_77e3135d_ctqr":"有效期","momInspectionCode_8eea22e7_3bcd":"检验编码","momBakingCount_0939d88d_8acc":"烘焙次数"}};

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
          const versionKey = "locationinventory/" + langCode + ".json";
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
