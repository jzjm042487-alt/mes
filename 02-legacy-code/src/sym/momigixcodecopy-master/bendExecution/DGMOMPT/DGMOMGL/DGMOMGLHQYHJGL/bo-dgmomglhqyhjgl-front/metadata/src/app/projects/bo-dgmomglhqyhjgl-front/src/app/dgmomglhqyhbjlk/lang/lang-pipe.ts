
import { Pipe, PipeTransform, Injectable } from '@angular/core';
import { TranslateService } from '@ngx-translate/core';
import { TranslateHttpLoader } from '@ngx-translate/http-loader';
import { Resolve, ActivatedRouteSnapshot, RouterStateSnapshot } from '@angular/router';
import { Observable, of } from 'rxjs';
import { catchError, switchMap } from "rxjs/operators";
import { HttpClient } from '@angular/common/http';
import { DomSanitizer} from '@angular/platform-browser';
import { BasePathService } from '@farris/rtf';
export function createTranslateLoader(http: HttpClient,version:string) {
  let versionSuffix = "";
  if (version) {
    versionSuffix = "?v=" + version;
  }
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjgl-front/dgmomglhqyhbjlk/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"QueryScheme/query-scheme-1/a3b6579f-944c-42b8-87c2-88f5c11f4d31":"实际最低温度","QueryScheme/query-scheme-1/a3b6579f-944c-42b8-87c2-88f5c11f4d31/placeHolder":"","QueryScheme/query-scheme-1/ae983bd8-19dc-4ba4-9aaa-7f4604dd164b":"实际最高温度","QueryScheme/query-scheme-1/ae983bd8-19dc-4ba4-9aaa-7f4604dd164b/placeHolder":"","QueryScheme/query-scheme-1/02ee5814-ac64-499f-b0e2-6cb7485824b3":"达到温度时间","QueryScheme/query-scheme-1/02ee5814-ac64-499f-b0e2-6cb7485824b3/placeHolder":"","QueryScheme/query-scheme-1/02ec9ac0-694a-442d-b2c5-70beaafd9e95":"开始烘焙时间","QueryScheme/query-scheme-1/02ec9ac0-694a-442d-b2c5-70beaafd9e95/placeHolder":"","QueryScheme/query-scheme-1/056369ac-18bd-45b4-9650-4bf60a467d24":"完成烘焙时间","QueryScheme/query-scheme-1/056369ac-18bd-45b4-9650-4bf60a467d24/placeHolder":"","momStartTime_02ec9ac0_mo4c":"开始烘焙时间","momActualMinTemperature_a3b6579f_sje9":"实际最低温度","momActualMaxTemperature_ae983bd8_p2em":"实际最高温度","momReachTemperatureTime_02ee5814_weud":"达到温度时间","momEndTime_056369ac_ahvj":"完成烘焙时间","momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialName_4cca22ea_tyiv":"物料名称","momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMaterialCode_75e6a53c_0zqm":"物料编码","momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomMark_35d9b771_nz8w":"牌号","momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomSpecifications_092e8d97_a89e":"规格","momInventoryId_MomInventoryId_MomlnOrOutBoundld_MomMaterialId_MomUnit_e4a653c4_umcr":"单位","momInventoryId_MomInventoryId_MomPhysicallnventory_7468c0a1_m9zk":"实物库存","momInventoryId_MomInventoryId_MomInspectionCode_de62522c_1vn7":"检验编码","momActualFurnacesNum_a1af5f13_tkoy":"烘焙数量","QueryScheme/query-scheme-1/5dffa7b5-b09d-4fc9-b986-2ba83f67862c":"数据新增和更新的人和时间","QueryScheme/query-scheme-1/5dffa7b5-b09d-4fc9-b986-2ba83f67862c/placeHolder":"","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/6130d077-2fd6-4ef3-acfa-a7a7697acb12":"主键","QueryScheme/query-scheme-1/6130d077-2fd6-4ef3-acfa-a7a7697acb12/placeHolder":"","QueryScheme/query-scheme-1/d6572600-b640-4010-b2af-fd480c65a24c":"版本","QueryScheme/query-scheme-1/d6572600-b640-4010-b2af-fd480c65a24c/placeHolder":"","QueryScheme/query-scheme-1/1a02c1b9-0ab2-4ad8-8be3-50186469859f":"烘机管理id","QueryScheme/query-scheme-1/1a02c1b9-0ab2-4ad8-8be3-50186469859f/placeHolder":"","QueryScheme/query-scheme-1/66a71163-c17c-44c6-863a-beea77ef2451":"主键","QueryScheme/query-scheme-1/66a71163-c17c-44c6-863a-beea77ef2451/placeHolder":"","QueryScheme/query-scheme-1/ecd3fc11-21b1-4cb1-8758-003fc9188e22":"烘机编号","QueryScheme/query-scheme-1/ecd3fc11-21b1-4cb1-8758-003fc9188e22/placeHolder":"","QueryScheme/query-scheme-1/7b7e053a-4909-46c0-af40-f50b5fab13e8":"烘机名称","QueryScheme/query-scheme-1/7b7e053a-4909-46c0-af40-f50b5fab13e8/placeHolder":"","QueryScheme/query-scheme-1/f1e948fd-fba6-4d70-90fc-5f2e82256c4a":"烘机类型","QueryScheme/query-scheme-1/f1e948fd-fba6-4d70-90fc-5f2e82256c4a/placeHolder":"","QueryScheme/query-scheme-1/f1e948fd-fba6-4d70-90fc-5f2e82256c4a/control/enumValues/0":"常规","QueryScheme/query-scheme-1/f1e948fd-fba6-4d70-90fc-5f2e82256c4a/control/enumValues/1":"核电","QueryScheme/query-scheme-1/794967ec-b0df-4fab-bd7e-30c0987e1d06":"库存明细id","QueryScheme/query-scheme-1/794967ec-b0df-4fab-bd7e-30c0987e1d06/placeHolder":"","QueryScheme/query-scheme-1/3c4ca620-610a-43c1-8bb1-1af37ef9cf02":"主键","QueryScheme/query-scheme-1/3c4ca620-610a-43c1-8bb1-1af37ef9cf02/placeHolder":"","QueryScheme/query-scheme-1/17fcfbe8-b7c7-4137-91d6-6686551545be":"物料信息id","QueryScheme/query-scheme-1/17fcfbe8-b7c7-4137-91d6-6686551545be/placeHolder":"","QueryScheme/query-scheme-1/de62522c-64b2-4cd4-8fa0-abb72dbdcbde":"检验编码","QueryScheme/query-scheme-1/de62522c-64b2-4cd4-8fa0-abb72dbdcbde/placeHolder":"","QueryScheme/query-scheme-1/7468c0a1-1ad7-4d5b-964c-60ad61218b49":"实物库存","QueryScheme/query-scheme-1/7468c0a1-1ad7-4d5b-964c-60ad61218b49/placeHolder":"","QueryScheme/query-scheme-1/5fb6a2d4-18e7-4e48-b413-e263692561a1":"有效期","QueryScheme/query-scheme-1/5fb6a2d4-18e7-4e48-b413-e263692561a1/placeHolder":"","QueryScheme/query-scheme-1/072328bf-f60a-4b64-854a-7334a84eea0f":"货位id","QueryScheme/query-scheme-1/072328bf-f60a-4b64-854a-7334a84eea0f/placeHolder":"","QueryScheme/query-scheme-1/35d9b771-ad36-403f-9ca4-b303861c6f11":"牌号","QueryScheme/query-scheme-1/35d9b771-ad36-403f-9ca4-b303861c6f11/placeHolder":"","QueryScheme/query-scheme-1/092e8d97-f531-4453-8037-3fc8669a0753":"规格","QueryScheme/query-scheme-1/092e8d97-f531-4453-8037-3fc8669a0753/placeHolder":"","QueryScheme/query-scheme-1/75e6a53c-feb4-41c1-a00a-f03da3ac60a0":"物料编码","QueryScheme/query-scheme-1/75e6a53c-feb4-41c1-a00a-f03da3ac60a0/placeHolder":"","QueryScheme/query-scheme-1/4cca22ea-fabb-49d3-9571-55173435627b":"物料名称","QueryScheme/query-scheme-1/4cca22ea-fabb-49d3-9571-55173435627b/placeHolder":"","QueryScheme/query-scheme-1/e4a653c4-20d6-420a-ae24-e0c4531c564b":"单位","QueryScheme/query-scheme-1/e4a653c4-20d6-420a-ae24-e0c4531c564b/placeHolder":"","QueryScheme/query-scheme-1/b733fefb-83df-4323-a86e-3c87ccc45fb9":"货位","QueryScheme/query-scheme-1/b733fefb-83df-4323-a86e-3c87ccc45fb9/placeHolder":"","QueryScheme/query-scheme-1/6f2af5fd-76a0-4c14-b4aa-9dffedec5b38":"操作人","QueryScheme/query-scheme-1/6f2af5fd-76a0-4c14-b4aa-9dffedec5b38/placeHolder":"","QueryScheme/query-scheme-1/99f053ad-05d4-43ba-b2f5-9214ef77cc10":"ID","QueryScheme/query-scheme-1/99f053ad-05d4-43ba-b2f5-9214ef77cc10/placeHolder":"","QueryScheme/query-scheme-1/c6284482-126f-4ebb-95bf-cb911114de92":"编号","QueryScheme/query-scheme-1/c6284482-126f-4ebb-95bf-cb911114de92/placeHolder":"","QueryScheme/query-scheme-1/74273ca4-e472-4bba-a936-00f1e44851e5":"名称","QueryScheme/query-scheme-1/74273ca4-e472-4bba-a936-00f1e44851e5/placeHolder":"","QueryScheme/query-scheme-1/143899c1-4075-4260-852f-37a40f9ff558":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/143899c1-4075-4260-852f-37a40f9ff558/placeHolder":"","QueryScheme/query-scheme-1/143899c1-4075-4260-852f-37a40f9ff558/control/enumValues/true":"true","QueryScheme/query-scheme-1/143899c1-4075-4260-852f-37a40f9ff558/control/enumValues/false":"false","QueryScheme/query-scheme-1/d9d3c7fe-746d-4d24-b8ca-657db4f0e21c":"完成烘焙时间","QueryScheme/query-scheme-1/d9d3c7fe-746d-4d24-b8ca-657db4f0e21c/placeHolder":"","QueryScheme/query-scheme-1/2c4e4aeb-e1c7-46fc-a77b-cfcd8b6533d7":"开始烘焙时间","QueryScheme/query-scheme-1/2c4e4aeb-e1c7-46fc-a77b-cfcd8b6533d7/placeHolder":"","QueryScheme/query-scheme-1/110019be-2492-4af1-8d8f-95bebd0185bf":"实际最低温度","QueryScheme/query-scheme-1/110019be-2492-4af1-8d8f-95bebd0185bf/placeHolder":"","QueryScheme/query-scheme-1/4c4d2d18-b751-47d1-becc-1c877795b964":"实际最高温度","QueryScheme/query-scheme-1/4c4d2d18-b751-47d1-becc-1c877795b964/placeHolder":"","QueryScheme/query-scheme-1/effaf34b-23c1-4f16-ab83-2f374b68e5a2":"达到温度时间","QueryScheme/query-scheme-1/effaf34b-23c1-4f16-ab83-2f374b68e5a2/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"烘焙记录卡","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momHJGLId_MomHJGLId_MomDryingMachineName_7b7e053a_rs10":"烘机名称","momInventoryId_MomInventoryId_MomMaterialId_MomMaterialCode_b44c3e8c_l75t":"物料编码","momInventoryId_MomInventoryId_MomMaterialId_MomMaterialName_278fc16c_tbtp":"物料名称","momInventoryId_MomInventoryId_MomMaterialId_MomMark_e6bdf0dc_zic1":"牌号","momInventoryId_MomInventoryId_MomMaterialId_MomSpecifications_e9042099_cwzt":"规格","momInspectionCode_a7975dd4_yxox":"检验编码","momInventoryId_MomInventoryId_MomMaterialId_MomUnit_1bbd059e_u7n6":"单位","momInventoryId_MomInventoryId_MomGoodsAllocation_MomGoodsAllocation_b733fefb_hpzm":"货位","momInventoryId_MomInventoryId_MomStartBakingTime_2c4e4aeb_94yj":"开始烘焙时间","momInventoryId_MomInventoryId_MomEndBakingTime_d9d3c7fe_gq17":"完成烘焙时间","momBakingNumber_6b211d32_ko3s":"烘焙数量","momBakingCount_aa6de294_te3j":"烘焙次数","momInventoryId_MomInventoryId_MomActualMinTemp_110019be_4741":"实际最低温度","momInventoryId_MomInventoryId_MomActualMaxTemp_4c4d2d18_c116":"实际最高温度","momInventoryId_MomInventoryId_MomReachTempTime_effaf34b_p3do":"达到温度时间","momEmployeeId_MomEmployeeId_Name_74273ca4_bhxa":"操作人","momCreateEdit_CreatedOn_5dffa7b5_2kma":"记录操作时间"}};
export const scope = "";

@Pipe({ name: 'lang' })
export class LangPipe implements PipeTransform {
  constructor(private translate: TranslateService, private http: HttpClient) { }
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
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
  transform(key: string, langCode: string, defaultValue?: string, useScope?: boolean) {
    if(useScope === true && scope) {
      key = scope + "_" + key;
    }
    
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqyhbjlk/" + langCode + ".json";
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
