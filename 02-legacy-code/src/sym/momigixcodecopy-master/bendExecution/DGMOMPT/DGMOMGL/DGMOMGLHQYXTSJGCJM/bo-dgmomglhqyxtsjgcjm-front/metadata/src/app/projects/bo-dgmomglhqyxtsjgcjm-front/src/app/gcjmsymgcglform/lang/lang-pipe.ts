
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/gcjmsymgcglform/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momAffiliatedCompany_0d19b38a_m99j":"所属公司","momAffiliatedBase_b9b54acb_y5a7":"所属基地","associatedCompany_AssociatedCompany_MomCompanyName_fae7d94f_jy7n":"公司名称","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/83bbf9fb-a40b-456b-8063-c20022e6a5f1":"主键","QueryScheme/query-scheme-1/83bbf9fb-a40b-456b-8063-c20022e6a5f1/placeHolder":"","QueryScheme/query-scheme-1/7e186abe-8310-4b9d-a049-d3c4a27591a9":"版本","QueryScheme/query-scheme-1/7e186abe-8310-4b9d-a049-d3c4a27591a9/placeHolder":"","QueryScheme/query-scheme-1/4a1acc18-0101-468f-ae3f-40c76c0f06b0":"状态","QueryScheme/query-scheme-1/4a1acc18-0101-468f-ae3f-40c76c0f06b0/placeHolder":"","QueryScheme/query-scheme-1/4a1acc18-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing":"制单","QueryScheme/query-scheme-1/4a1acc18-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval":"提交审批","QueryScheme/query-scheme-1/4a1acc18-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved":"审批通过","QueryScheme/query-scheme-1/4a1acc18-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed":"审批不通过","QueryScheme/query-scheme-1/398b04ae-ad8f-4da3-a430-c8a7f2162135":"流程实例","QueryScheme/query-scheme-1/398b04ae-ad8f-4da3-a430-c8a7f2162135/placeHolder":"","QueryScheme/query-scheme-1/80ea663a-5231-45a3-bf1f-d0f365c6003f":"工厂编码","QueryScheme/query-scheme-1/80ea663a-5231-45a3-bf1f-d0f365c6003f/placeHolder":"","QueryScheme/query-scheme-1/eaa336fb-1c61-4978-ad3d-1a544ad6b94c":"工厂名称","QueryScheme/query-scheme-1/eaa336fb-1c61-4978-ad3d-1a544ad6b94c/placeHolder":"","QueryScheme/query-scheme-1/bdd12694-1ada-46bf-a090-8ca5a34df6f3":"工厂短名","QueryScheme/query-scheme-1/bdd12694-1ada-46bf-a090-8ca5a34df6f3/placeHolder":"","QueryScheme/query-scheme-1/6619f745-2f19-4895-ac58-708a7afb4bea":"工厂类型","QueryScheme/query-scheme-1/6619f745-2f19-4895-ac58-708a7afb4bea/placeHolder":"","QueryScheme/query-scheme-1/c9a09504-9d34-4780-9661-f2b5b9593313":"工厂地址","QueryScheme/query-scheme-1/c9a09504-9d34-4780-9661-f2b5b9593313/placeHolder":"","QueryScheme/query-scheme-1/0d19b38a-f23c-4e10-aa0b-6d5a391fd23d":"所属公司","QueryScheme/query-scheme-1/0d19b38a-f23c-4e10-aa0b-6d5a391fd23d/placeHolder":"","QueryScheme/query-scheme-1/a54b500f-58a4-49a9-bc9b-d6bdad5272b0":"数据类型（备用）","QueryScheme/query-scheme-1/a54b500f-58a4-49a9-bc9b-d6bdad5272b0/placeHolder":"","QueryScheme/query-scheme-1/8607de22-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/8607de22-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/8607de22-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/8607de22-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/8607de22-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/8607de22-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/8607de22-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/8607de22-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/2f0c2250-95eb-41e8-8b80-d51f29cd3a66":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/2f0c2250-95eb-41e8-8b80-d51f29cd3a66/placeHolder":"","QueryScheme/query-scheme-1/44ed366b-41b7-4c7c-82b1-711277dfe194":"备用字段1","QueryScheme/query-scheme-1/44ed366b-41b7-4c7c-82b1-711277dfe194/placeHolder":"","QueryScheme/query-scheme-1/89680ae7-1fc3-4c8c-9f56-d0a05a7b9de1":"备用字段2","QueryScheme/query-scheme-1/89680ae7-1fc3-4c8c-9f56-d0a05a7b9de1/placeHolder":"","QueryScheme/query-scheme-1/65771996-d455-459c-8d6b-b7dfa231359b":"备用字段3","QueryScheme/query-scheme-1/65771996-d455-459c-8d6b-b7dfa231359b/placeHolder":"","QueryScheme/query-scheme-1/b4dacdb6-dbb2-42e3-844d-76167a6246b2":"备用字段4","QueryScheme/query-scheme-1/b4dacdb6-dbb2-42e3-844d-76167a6246b2/placeHolder":"","QueryScheme/query-scheme-1/c493ae58-ee4d-4288-87bc-519131a7fcfe":"备用字段5","QueryScheme/query-scheme-1/c493ae58-ee4d-4288-87bc-519131a7fcfe/placeHolder":"","QueryScheme/query-scheme-1/3563d204-5424-4390-8017-6287146349b6":"备用字段6","QueryScheme/query-scheme-1/3563d204-5424-4390-8017-6287146349b6/placeHolder":"","QueryScheme/query-scheme-1/69cf7672-87a6-4df1-a6d6-72c86bdb90e9":"备用字段7","QueryScheme/query-scheme-1/69cf7672-87a6-4df1-a6d6-72c86bdb90e9/placeHolder":"","QueryScheme/query-scheme-1/0cfea577-7aab-4a10-9841-3e80530891ad":"备用字段8","QueryScheme/query-scheme-1/0cfea577-7aab-4a10-9841-3e80530891ad/placeHolder":"","QueryScheme/query-scheme-1/3a54aca8-5a1e-46e5-97c3-33fb95767376":"备用字段9","QueryScheme/query-scheme-1/3a54aca8-5a1e-46e5-97c3-33fb95767376/placeHolder":"","QueryScheme/query-scheme-1/1ce224d2-7550-4fc1-a951-5bba09518c0a":"备用字段10","QueryScheme/query-scheme-1/1ce224d2-7550-4fc1-a951-5bba09518c0a/placeHolder":"","QueryScheme/query-scheme-1/b9b54acb-7d5d-4590-abb0-195b0fcb76e9":"所属基地","QueryScheme/query-scheme-1/b9b54acb-7d5d-4590-abb0-195b0fcb76e9/placeHolder":"","QueryScheme/query-scheme-1/b9b54acb-7d5d-4590-abb0-195b0fcb76e9/control/help/dialogTitle":"","root-component":"","root-layout":"","query-scheme-container-hsai":"","Section/query-scheme-container-hsai/mainTitle":"","Section/query-scheme-container-hsai/subTitle":"","query-scheme-hsai":"默认筛选方案","QueryScheme/query-scheme-hsai/filterText":"筛选","QueryScheme/query-scheme-hsai/80ea663a-5231-45a3-bf1f-d0f365c6003f":"工厂编码","QueryScheme/query-scheme-hsai/80ea663a-5231-45a3-bf1f-d0f365c6003f/placeHolder":"","QueryScheme/query-scheme-hsai/eaa336fb-1c61-4978-ad3d-1a544ad6b94c":"工厂名称","QueryScheme/query-scheme-hsai/eaa336fb-1c61-4978-ad3d-1a544ad6b94c/placeHolder":"","QueryScheme/query-scheme-hsai/23fb2c52-3958-41de-8fd2-581c08bf3909":"所属基地","QueryScheme/query-scheme-hsai/23fb2c52-3958-41de-8fd2-581c08bf3909/placeHolder":"","QueryScheme/query-scheme-hsai/23fb2c52-3958-41de-8fd2-581c08bf3909/control/help/dialogTitle":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工厂管理表单","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","button-approve":"提交审批","button-cancel-approve":"取消提交审批","toolBarItem-w3k8":"删除","page-main":"","modalcontainer_9345":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momFactoryCode_80ea663a_kbed":"工厂编码","momFactoryName_eaa336fb_vmmm":"工厂名称","momFactoryShortName_bdd12694_ja26":"工厂短名","momFactoryType_6619f745_9zqs":"工厂类型","momFactoryAddress_c9a09504_wlz0":"工厂地址","associatedArea_AssociatedArea_MomBaseName_23fb2c52_l0vs":"所属基地","momCreateEdit_CreatedBy_8607de22_se7e":"创建人","momCreateEdit_CreatedOn_8607de22_9b2j":"创建时间","momCreateEdit_LastChangedBy_8607de22_36g9":"最后修改人","momCreateEdit_LastChangedOn_8607de22_1uyc":"最后修改时间","modalcontainer_9345_gcjmsymgcglwhform_momAffiliatedCompany_1423ffd9_8ugq":"所属公司","modalcontainer_9345_gcjmsymgcglwhform_LookupEdit/momAffiliatedCompany_1423ffd9_8ugq/placeHolder":"","modalcontainer_9345_gcjmsymgcglwhform_LookupEdit/momAffiliatedCompany_1423ffd9_8ugq/dialogTitle":"","modalcontainer_9345_gcjmsymgcglwhform_associatedArea_AssociatedArea_MomBaseName_4ae78f2d_ghod":"所属基地","modalcontainer_9345_gcjmsymgcglwhform_LookupEdit/associatedArea_AssociatedArea_MomBaseName_4ae78f2d_ghod/placeHolder":"","modalcontainer_9345_gcjmsymgcglwhform_LookupEdit/associatedArea_AssociatedArea_MomBaseName_4ae78f2d_ghod/dialogTitle":"","modalcontainer_9345_gcjmsymgcglwhform_TextBox/associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9/placeHolder":"","modalcontainer_9345_gcjmsymgcglwhform_momAffiliatedBase_55cd95b9_ryw3":"所属基地","modalcontainer_9345_gcjmsymgcglwhform_LookupEdit/momAffiliatedBase_55cd95b9_ryw3/placeHolder":"","modalcontainer_9345_gcjmsymgcglwhform_LookupEdit/momAffiliatedBase_55cd95b9_ryw3/dialogTitle":"","modalcontainer_9345_gcjmsymgcglwhform_root-component":"","modalcontainer_9345_gcjmsymgcglwhform_root-layout":"","modalcontainer_9345_gcjmsymgcglwhform_page-layout":"","modalcontainer_9345_gcjmsymgcglwhform_page-container":"","modalcontainer_9345_gcjmsymgcglwhform_page-header":"","modalcontainer_9345_gcjmsymgcglwhform_header-nav":"","modalcontainer_9345_gcjmsymgcglwhform_header-title-container":"","modalcontainer_9345_gcjmsymgcglwhform_page-header-title":"","modalcontainer_9345_gcjmsymgcglwhform_title":"工厂管理维护表单","modalcontainer_9345_gcjmsymgcglwhform_page-header-toolbar":"","modalcontainer_9345_gcjmsymgcglwhform_button-add":"新增","modalcontainer_9345_gcjmsymgcglwhform_button-edit":"编辑","modalcontainer_9345_gcjmsymgcglwhform_basic-form-component-ref":"","modalcontainer_9345_gcjmsymgcglwhform_footer-buttons":"","modalcontainer_9345_gcjmsymgcglwhform_button-save":"保存","modalcontainer_9345_gcjmsymgcglwhform_button-cancel":"取消","modalcontainer_9345_gcjmsymgcglwhform_basic-form-component":"","modalcontainer_9345_gcjmsymgcglwhform_basic-form-section":"","modalcontainer_9345_gcjmsymgcglwhform_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_9345_gcjmsymgcglwhform_Section/basic-form-section/subTitle":"","modalcontainer_9345_gcjmsymgcglwhform_basic-form-layout":"","modalcontainer_9345_gcjmsymgcglwhform_momFactoryCode_3c4fce08_1n42":"工厂编码","modalcontainer_9345_gcjmsymgcglwhform_TextBox/momFactoryCode_3c4fce08_1n42/placeHolder":"","modalcontainer_9345_gcjmsymgcglwhform_momFactoryName_c306b650_y533":"工厂名称","modalcontainer_9345_gcjmsymgcglwhform_TextBox/momFactoryName_c306b650_y533/placeHolder":"","modalcontainer_9345_gcjmsymgcglwhform_momFactoryShortName_2d4f190b_eshj":"工厂短名","modalcontainer_9345_gcjmsymgcglwhform_TextBox/momFactoryShortName_2d4f190b_eshj/placeHolder":"","modalcontainer_9345_gcjmsymgcglwhform_momFactoryType_53fc1b37_pvfm":"工厂类型","modalcontainer_9345_gcjmsymgcglwhform_TextBox/momFactoryType_53fc1b37_pvfm/placeHolder":"","modalcontainer_9345_gcjmsymgcglwhform_momFactoryAddress_ea7ef11e_zesm":"工厂地址","modalcontainer_9345_gcjmsymgcglwhform_TextBox/momFactoryAddress_ea7ef11e_zesm/placeHolder":"","modalcontainer_9345_gcjmsymgcglwhform_associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9":"所属基地","modalcontainer_9345_gcjmsymgcglwhform_LookupEdit/associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9/placeHolder":"","modalcontainer_9345_gcjmsymgcglwhform_LookupEdit/associatedArea_AssociatedArea_MomBaseName_4ae78f2d_deg9/dialogTitle":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "gcjmsymgcglform/" + langCode + ".json";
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
