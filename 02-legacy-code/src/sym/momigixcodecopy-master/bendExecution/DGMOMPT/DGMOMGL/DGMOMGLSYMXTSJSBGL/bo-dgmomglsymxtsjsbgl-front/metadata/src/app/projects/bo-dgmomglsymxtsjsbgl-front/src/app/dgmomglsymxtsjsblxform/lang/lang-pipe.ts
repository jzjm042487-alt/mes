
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglsymxtsjsbgl-front/dgmomglsymxtsjsblxform/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-approve":"提交审批","button-cancel-approve":"取消提交审批","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/bcb45137-b070-4e59-8330-998aa7a50eb8":"主键","QueryScheme/query-scheme-1/bcb45137-b070-4e59-8330-998aa7a50eb8/placeHolder":"","QueryScheme/query-scheme-1/d5456389-4750-49c3-ad8f-9c99f3e9c515":"版本","QueryScheme/query-scheme-1/d5456389-4750-49c3-ad8f-9c99f3e9c515/placeHolder":"","QueryScheme/query-scheme-1/d4519f2c-0101-468f-ae3f-40c76c0f06b0":"状态","QueryScheme/query-scheme-1/d4519f2c-0101-468f-ae3f-40c76c0f06b0/placeHolder":"","QueryScheme/query-scheme-1/d4519f2c-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Billing":"制单","QueryScheme/query-scheme-1/d4519f2c-0101-468f-ae3f-40c76c0f06b0/control/enumValues/SubmitApproval":"提交审批","QueryScheme/query-scheme-1/d4519f2c-0101-468f-ae3f-40c76c0f06b0/control/enumValues/Approved":"审批通过","QueryScheme/query-scheme-1/d4519f2c-0101-468f-ae3f-40c76c0f06b0/control/enumValues/ApprovalNotPassed":"审批不通过","QueryScheme/query-scheme-1/d951743a-ad8f-4da3-a430-c8a7f2162135":"流程实例","QueryScheme/query-scheme-1/d951743a-ad8f-4da3-a430-c8a7f2162135/placeHolder":"","QueryScheme/query-scheme-1/af009806-2294-416f-b49b-45a661cdbb9c":"类别编码","QueryScheme/query-scheme-1/af009806-2294-416f-b49b-45a661cdbb9c/placeHolder":"","QueryScheme/query-scheme-1/251f255b-fe55-4a31-840a-f3a2a575ed0b":"类别名称","QueryScheme/query-scheme-1/251f255b-fe55-4a31-840a-f3a2a575ed0b/placeHolder":"","QueryScheme/query-scheme-1/460f61a4-d24c-4bd7-bce3-4d963b354283":"工厂","QueryScheme/query-scheme-1/460f61a4-d24c-4bd7-bce3-4d963b354283/placeHolder":"","QueryScheme/query-scheme-1/9a5ac648-c2ea-45e0-ae1b-7d8391ec4b62":"备用字段1","QueryScheme/query-scheme-1/9a5ac648-c2ea-45e0-ae1b-7d8391ec4b62/placeHolder":"","QueryScheme/query-scheme-1/f7d13675-6ffc-4cba-9789-91d265add3f8":"备用字段2","QueryScheme/query-scheme-1/f7d13675-6ffc-4cba-9789-91d265add3f8/placeHolder":"","QueryScheme/query-scheme-1/5e4cad56-6a0c-48ac-b7fe-b5a14f1bf85a":"备用字段3","QueryScheme/query-scheme-1/5e4cad56-6a0c-48ac-b7fe-b5a14f1bf85a/placeHolder":"","QueryScheme/query-scheme-1/027f5cec-69f4-4e16-a0ed-30a6f9f797d6":"备用字段4","QueryScheme/query-scheme-1/027f5cec-69f4-4e16-a0ed-30a6f9f797d6/placeHolder":"","QueryScheme/query-scheme-1/ce5a83a3-4eac-4b2c-a3b9-4f807cabc326":"备用字段5","QueryScheme/query-scheme-1/ce5a83a3-4eac-4b2c-a3b9-4f807cabc326/placeHolder":"","QueryScheme/query-scheme-1/78b0ac2c-d9f8-468d-bf0a-4daab6facac0":"备用字段6","QueryScheme/query-scheme-1/78b0ac2c-d9f8-468d-bf0a-4daab6facac0/placeHolder":"","QueryScheme/query-scheme-1/bb86042e-bdb3-40b6-8c24-32db9f312285":"备用字段7","QueryScheme/query-scheme-1/bb86042e-bdb3-40b6-8c24-32db9f312285/placeHolder":"","QueryScheme/query-scheme-1/e4ed7b68-9847-4fdc-ae6e-c72180d9b007":"备用字段8","QueryScheme/query-scheme-1/e4ed7b68-9847-4fdc-ae6e-c72180d9b007/placeHolder":"","QueryScheme/query-scheme-1/943d6d6b-39d5-4def-a068-cc45a346fc23":"备用字段9","QueryScheme/query-scheme-1/943d6d6b-39d5-4def-a068-cc45a346fc23/placeHolder":"","QueryScheme/query-scheme-1/eb7fc001-db35-42c2-8939-c9e068f895d4":"备用字段10","QueryScheme/query-scheme-1/eb7fc001-db35-42c2-8939-c9e068f895d4/placeHolder":"","QueryScheme/query-scheme-1/0008d11d-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/0008d11d-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/0008d11d-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/0008d11d-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/0008d11d-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/0008d11d-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/0008d11d-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/0008d11d-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/839a3171-cffe-48f7-a82c-76338db3520b":"是否弃用(0:否，1: 是)","QueryScheme/query-scheme-1/839a3171-cffe-48f7-a82c-76338db3520b/placeHolder":"","QueryScheme/query-scheme-1/75e6f73e-92d8-4e2d-a4b2-f605b24d98b1":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/75e6f73e-92d8-4e2d-a4b2-f605b24d98b1/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"设备类型","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","toolBarItem_7690":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_7178":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momCategoryCode_af009806_x8nf":"类别编码","momCategoryName_251f255b_5uwz":"类别名称","momFactory_460f61a4_vf0g":"工厂","momRemarks_f4410793_722h":"备注","modalcontainer_7178_dgmomglsymxtsjsblxwhform_TextBox/momFactory_89588ad3_ntno/placeHolder":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_root-component":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_root-layout":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_page-layout":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_page-container":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_page-header":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_header-nav":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_header-title-container":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_page-header-title":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_title":"设备类型维护表单","modalcontainer_7178_dgmomglsymxtsjsblxwhform_page-header-toolbar":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-add":"新增","modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-edit":"编辑","modalcontainer_7178_dgmomglsymxtsjsblxwhform_basic-form-component-ref":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_footer-buttons":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-approve":"提交","modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-cancel-approve":"取消提交","modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-save":"保存","modalcontainer_7178_dgmomglsymxtsjsblxwhform_button-cancel":"取消","modalcontainer_7178_dgmomglsymxtsjsblxwhform_basic-form-component":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_basic-form-section":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_Section/basic-form-section/mainTitle":"填报信息","modalcontainer_7178_dgmomglsymxtsjsblxwhform_Section/basic-form-section/subTitle":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_basic-form-layout":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_momCategoryCode_149f1904_9x7b":"类别编码","modalcontainer_7178_dgmomglsymxtsjsblxwhform_TextBox/momCategoryCode_149f1904_9x7b/placeHolder":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_momCategoryName_0c5cd30d_e8c5":"类别名称","modalcontainer_7178_dgmomglsymxtsjsblxwhform_TextBox/momCategoryName_0c5cd30d_e8c5/placeHolder":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_momFactory_89588ad3_ntno":"工厂","modalcontainer_7178_dgmomglsymxtsjsblxwhform_LookupEdit/momFactory_89588ad3_ntno/placeHolder":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_LookupEdit/momFactory_89588ad3_ntno/dialogTitle":"","modalcontainer_7178_dgmomglsymxtsjsblxwhform_momRemarks_72094f17_4m5c":"备注","modalcontainer_7178_dgmomglsymxtsjsblxwhform_MultiTextBox/momRemarks_72094f17_4m5c/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglsymxtsjsbgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglsymxtsjsblxform/" + langCode + ".json";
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
