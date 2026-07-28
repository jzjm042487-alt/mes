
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/gcjmsymcqglform/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-approve":"提交审批","button-cancel-approve":"取消提交审批","momAffiliatedFactory_c3fd2dc6_jyrv":"所属工厂","associatedArea_AssociatedArea_MomBaseName_a435a2b1_w7vt":"基地名称","associatedCompany_AssociatedCompany_MomCompanyName_d1c30b18_wq8f":"公司名称","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/7c34639b-78f9-4659-872c-db68d69f7075":"主键","QueryScheme/query-scheme-1/7c34639b-78f9-4659-872c-db68d69f7075/placeHolder":"","QueryScheme/query-scheme-1/4609740d-b102-4afb-9659-1fee8ff5deaf":"版本","QueryScheme/query-scheme-1/4609740d-b102-4afb-9659-1fee8ff5deaf/placeHolder":"","QueryScheme/query-scheme-1/88f4fbe5-0101-468f-ae3f-40c76c0f06b0":"状态","QueryScheme/query-scheme-1/88f4fbe5-0101-468f-ae3f-40c76c0f06b0/placeHolder":"","QueryScheme/query-scheme-1/88f4fbe5-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing":"制单","QueryScheme/query-scheme-1/88f4fbe5-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval":"提交审批","QueryScheme/query-scheme-1/88f4fbe5-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved":"审批通过","QueryScheme/query-scheme-1/88f4fbe5-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed":"审批不通过","QueryScheme/query-scheme-1/3d83f839-ad8f-4da3-a430-c8a7f2162135":"流程实例","QueryScheme/query-scheme-1/3d83f839-ad8f-4da3-a430-c8a7f2162135/placeHolder":"","QueryScheme/query-scheme-1/b19615ad-7599-4b05-b470-a9e119fd783c":"厂区编码","QueryScheme/query-scheme-1/b19615ad-7599-4b05-b470-a9e119fd783c/placeHolder":"","QueryScheme/query-scheme-1/81bf94ae-f56d-44ed-af06-3b46c4ae9773":"厂区名称","QueryScheme/query-scheme-1/81bf94ae-f56d-44ed-af06-3b46c4ae9773/placeHolder":"","QueryScheme/query-scheme-1/487865c3-107f-40f0-9177-4c4512d043de":"厂区类型","QueryScheme/query-scheme-1/487865c3-107f-40f0-9177-4c4512d043de/placeHolder":"","QueryScheme/query-scheme-1/c3fd2dc6-1a9a-4bb0-a178-b799083fe5dc":"所属工厂","QueryScheme/query-scheme-1/c3fd2dc6-1a9a-4bb0-a178-b799083fe5dc/placeHolder":"","QueryScheme/query-scheme-1/c3fd2dc6-1a9a-4bb0-a178-b799083fe5dc/control/help/dialogTitle":"","QueryScheme/query-scheme-1/3fd685a7-fda9-4739-9826-f0e7d3d10e39":"数据类型（备用）","QueryScheme/query-scheme-1/3fd685a7-fda9-4739-9826-f0e7d3d10e39/placeHolder":"","QueryScheme/query-scheme-1/bf6d75ab-a8a7-4a51-9fd6-0fbcfbe957e6":"备注","QueryScheme/query-scheme-1/bf6d75ab-a8a7-4a51-9fd6-0fbcfbe957e6/placeHolder":"","QueryScheme/query-scheme-1/be2dd53c-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/be2dd53c-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/be2dd53c-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/be2dd53c-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/be2dd53c-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/be2dd53c-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/be2dd53c-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/be2dd53c-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/af906d6c-8097-4403-bfda-4c58ed728ff2":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/af906d6c-8097-4403-bfda-4c58ed728ff2/placeHolder":"","QueryScheme/query-scheme-1/94f74bc6-38b6-4118-854b-dafdecd4215c":"备用字段1","QueryScheme/query-scheme-1/94f74bc6-38b6-4118-854b-dafdecd4215c/placeHolder":"","QueryScheme/query-scheme-1/22d8bf0d-bb78-485a-aac6-336caaec9a8a":"备用字段2","QueryScheme/query-scheme-1/22d8bf0d-bb78-485a-aac6-336caaec9a8a/placeHolder":"","QueryScheme/query-scheme-1/dd896eda-db01-4645-996e-604af18ac798":"备用字段3","QueryScheme/query-scheme-1/dd896eda-db01-4645-996e-604af18ac798/placeHolder":"","QueryScheme/query-scheme-1/96ccaf6a-246b-4120-a27c-5d1b201e3eea":"备用字段4","QueryScheme/query-scheme-1/96ccaf6a-246b-4120-a27c-5d1b201e3eea/placeHolder":"","QueryScheme/query-scheme-1/59b3afab-92ba-4b16-a04f-e5c2b67a4e27":"备用字段5","QueryScheme/query-scheme-1/59b3afab-92ba-4b16-a04f-e5c2b67a4e27/placeHolder":"","QueryScheme/query-scheme-1/1a122c94-a25d-4ccd-994e-b5d43b24cde2":"备用字段6","QueryScheme/query-scheme-1/1a122c94-a25d-4ccd-994e-b5d43b24cde2/placeHolder":"","QueryScheme/query-scheme-1/42469050-95ed-4163-a7ab-77ae5c0e2d75":"备用字段7","QueryScheme/query-scheme-1/42469050-95ed-4163-a7ab-77ae5c0e2d75/placeHolder":"","QueryScheme/query-scheme-1/3d4e56fb-2ec1-4937-8cef-f93681de4154":"备用字段8","QueryScheme/query-scheme-1/3d4e56fb-2ec1-4937-8cef-f93681de4154/placeHolder":"","QueryScheme/query-scheme-1/ce0731f0-bd39-49e3-8743-af2d38442089":"备用字段9","QueryScheme/query-scheme-1/ce0731f0-bd39-49e3-8743-af2d38442089/placeHolder":"","QueryScheme/query-scheme-1/0d2be075-6408-414a-ad97-f3253478176c":"备用字段10","QueryScheme/query-scheme-1/0d2be075-6408-414a-ad97-f3253478176c/placeHolder":"","QueryScheme/query-scheme-1/b429dfef-d950-41bc-8b56-4cf620e406aa":"所属工厂","QueryScheme/query-scheme-1/b429dfef-d950-41bc-8b56-4cf620e406aa/placeHolder":"","QueryScheme/query-scheme-1/b429dfef-d950-41bc-8b56-4cf620e406aa/control/help/dialogTitle":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"厂区管理表单","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","toolBarItem-fbnl":"删除","page-main":"","modalcontainer_7657":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momPlantCode_b19615ad_y0ms":"厂区编码","momPlantName_81bf94ae_io2w":"厂区名称","momPlantType_487865c3_xflg":"厂区类型","momAssociatedFactory_MomAssociatedFactory_MomFactoryName_b429dfef_tga9":"所属工厂","momCreateEdit_CreatedBy_be2dd53c_ad8p":"创建人","momCreateEdit_CreatedOn_be2dd53c_74c9":"创建时间","momCreateEdit_LastChangedBy_be2dd53c_gc0j":"最后修改人","momCreateEdit_LastChangedOn_be2dd53c_l0n2":"最后修改时间","modalcontainer_7657_gcjmsymcqglwhform_momAffiliatedFactory_f91d7473_1i9t":"所属工厂","modalcontainer_7657_gcjmsymcqglwhform_LookupEdit/momAffiliatedFactory_f91d7473_1i9t/placeHolder":"","modalcontainer_7657_gcjmsymcqglwhform_LookupEdit/momAffiliatedFactory_f91d7473_1i9t/dialogTitle":"","modalcontainer_7657_gcjmsymcqglwhform_root-component":"","modalcontainer_7657_gcjmsymcqglwhform_root-layout":"","modalcontainer_7657_gcjmsymcqglwhform_page-layout":"","modalcontainer_7657_gcjmsymcqglwhform_page-container":"","modalcontainer_7657_gcjmsymcqglwhform_page-header":"","modalcontainer_7657_gcjmsymcqglwhform_header-nav":"","modalcontainer_7657_gcjmsymcqglwhform_header-title-container":"","modalcontainer_7657_gcjmsymcqglwhform_page-header-title":"","modalcontainer_7657_gcjmsymcqglwhform_title":"厂区管理维护表单","modalcontainer_7657_gcjmsymcqglwhform_page-header-toolbar":"","modalcontainer_7657_gcjmsymcqglwhform_button-add":"新增","modalcontainer_7657_gcjmsymcqglwhform_button-edit":"编辑","modalcontainer_7657_gcjmsymcqglwhform_basic-form-component-ref":"","modalcontainer_7657_gcjmsymcqglwhform_footer-buttons":"","modalcontainer_7657_gcjmsymcqglwhform_button-approve":"提交","modalcontainer_7657_gcjmsymcqglwhform_button-cancel-approve":"取消提交","modalcontainer_7657_gcjmsymcqglwhform_button-save":"保存","modalcontainer_7657_gcjmsymcqglwhform_button-cancel":"取消","modalcontainer_7657_gcjmsymcqglwhform_basic-form-component":"","modalcontainer_7657_gcjmsymcqglwhform_basic-form-section":"","modalcontainer_7657_gcjmsymcqglwhform_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_7657_gcjmsymcqglwhform_Section/basic-form-section/subTitle":"","modalcontainer_7657_gcjmsymcqglwhform_basic-form-layout":"","modalcontainer_7657_gcjmsymcqglwhform_momPlantCode_58e91308_a6cb":"厂区编码","modalcontainer_7657_gcjmsymcqglwhform_TextBox/momPlantCode_58e91308_a6cb/placeHolder":"","modalcontainer_7657_gcjmsymcqglwhform_momPlantName_f65493a1_vdpr":"厂区名称","modalcontainer_7657_gcjmsymcqglwhform_TextBox/momPlantName_f65493a1_vdpr/placeHolder":"","modalcontainer_7657_gcjmsymcqglwhform_momPlantType_1046db30_y6th":"厂区类型","modalcontainer_7657_gcjmsymcqglwhform_TextBox/momPlantType_1046db30_y6th/placeHolder":"","modalcontainer_7657_gcjmsymcqglwhform_momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utny":"工厂名称","modalcontainer_7657_gcjmsymcqglwhform_LookupEdit/momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utny/placeHolder":"","modalcontainer_7657_gcjmsymcqglwhform_LookupEdit/momAssociatedFactory_MomAssociatedFactory_MomFactoryName_775254cc_utny/dialogTitle":""}};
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
          const versionKey = "gcjmsymcqglform/" + langCode + ".json";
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
