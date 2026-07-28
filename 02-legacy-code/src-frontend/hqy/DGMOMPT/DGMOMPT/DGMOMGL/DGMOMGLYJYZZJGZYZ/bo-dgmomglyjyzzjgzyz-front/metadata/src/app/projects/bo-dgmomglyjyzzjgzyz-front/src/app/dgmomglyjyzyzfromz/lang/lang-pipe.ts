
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgzyz-front/dgmomglyjyzyzfromz/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-view":"查看","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/5319771b-fd95-4d8b-9692-344b963422d8":"主键","QueryScheme/query-scheme-1/5319771b-fd95-4d8b-9692-344b963422d8/placeHolder":"","QueryScheme/query-scheme-1/331164b7-ccf3-4ea3-9222-b78ce2049f4a":"版本","QueryScheme/query-scheme-1/331164b7-ccf3-4ea3-9222-b78ce2049f4a/placeHolder":"","QueryScheme/query-scheme-1/bb9719c3-c755-4c20-9a7e-225e93c8c0cb":"作业组编码","QueryScheme/query-scheme-1/bb9719c3-c755-4c20-9a7e-225e93c8c0cb/placeHolder":"","QueryScheme/query-scheme-1/c1ac771c-14eb-4918-9e97-e8ddf1c8187a":"作业组名称","QueryScheme/query-scheme-1/c1ac771c-14eb-4918-9e97-e8ddf1c8187a/placeHolder":"","QueryScheme/query-scheme-1/36f3b407-ecc2-44bc-9911-3af5c3ba3e95":"所属工厂","QueryScheme/query-scheme-1/36f3b407-ecc2-44bc-9911-3af5c3ba3e95/placeHolder":"","QueryScheme/query-scheme-1/f11f45eb-65f6-4b95-9671-27fd7d2099c8":"工厂名称","QueryScheme/query-scheme-1/f11f45eb-65f6-4b95-9671-27fd7d2099c8/placeHolder":"","QueryScheme/query-scheme-1/7fd45ddf-0668-44da-9b63-6ea558f7cbcc":"备用字段1","QueryScheme/query-scheme-1/7fd45ddf-0668-44da-9b63-6ea558f7cbcc/placeHolder":"","QueryScheme/query-scheme-1/1a54a59e-2c13-4b75-8508-196bb5113f94":"备用字段2","QueryScheme/query-scheme-1/1a54a59e-2c13-4b75-8508-196bb5113f94/placeHolder":"","QueryScheme/query-scheme-1/02dafa00-5888-4d44-8375-ed37d67b23d2":"备用字段3","QueryScheme/query-scheme-1/02dafa00-5888-4d44-8375-ed37d67b23d2/placeHolder":"","QueryScheme/query-scheme-1/cef871c4-0df8-4172-a6e3-05395366c6bc":"备用字段4","QueryScheme/query-scheme-1/cef871c4-0df8-4172-a6e3-05395366c6bc/placeHolder":"","QueryScheme/query-scheme-1/9caf35cf-7b06-401d-a665-7a0382371b62":"备用字段5","QueryScheme/query-scheme-1/9caf35cf-7b06-401d-a665-7a0382371b62/placeHolder":"","QueryScheme/query-scheme-1/d6fa2e5b-a1d2-4dc3-be84-3e7a4c8e56ef":"备用字段6","QueryScheme/query-scheme-1/d6fa2e5b-a1d2-4dc3-be84-3e7a4c8e56ef/placeHolder":"","QueryScheme/query-scheme-1/e9220ad6-ddec-4a71-8abe-00e047e2fc6a":"备用字段7","QueryScheme/query-scheme-1/e9220ad6-ddec-4a71-8abe-00e047e2fc6a/placeHolder":"","QueryScheme/query-scheme-1/38092425-6e66-406a-8ebe-506cb9cae920":"备用字段8","QueryScheme/query-scheme-1/38092425-6e66-406a-8ebe-506cb9cae920/placeHolder":"","QueryScheme/query-scheme-1/192dfaa1-50ab-4c40-af66-725a2418f28d":"备用字段9","QueryScheme/query-scheme-1/192dfaa1-50ab-4c40-af66-725a2418f28d/placeHolder":"","QueryScheme/query-scheme-1/94e5b2db-0387-41fb-8773-0db029a73fb8":"备用字段10","QueryScheme/query-scheme-1/94e5b2db-0387-41fb-8773-0db029a73fb8/placeHolder":"","QueryScheme/query-scheme-1/be4eb777-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/be4eb777-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/be4eb777-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/be4eb777-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/be4eb777-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/be4eb777-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/be4eb777-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/be4eb777-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/938bca26-a73f-444c-970c-843743d29a43":"数据状态(0:有效，1:无效)","QueryScheme/query-scheme-1/938bca26-a73f-444c-970c-843743d29a43/placeHolder":"","QueryScheme/query-scheme-1/938bca26-a73f-444c-970c-843743d29a43/control/enumValues/true":"true","QueryScheme/query-scheme-1/938bca26-a73f-444c-970c-843743d29a43/control/enumValues/false":"false","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"作业组管理","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-delete":"批量删除","page-main":"","data-grid-component-ref":"","modalcontainer_3075":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momJobGroupCode_bb9719c3_hk2m":"作业组编码","momJobGroupName_c1ac771c_ld9i":"作业组名称","momFactoryName_MomFactoryName_MomFactoryName_f11f45eb_bk23":"工厂名称","momCreateEdit_CreatedBy_be4eb777_s430":"创建人","momCreateEdit_CreatedOn_be4eb777_p061":"创建时间","momCreateEdit_LastChangedBy_be4eb777_w7zd":"最后修改人","momCreateEdit_LastChangedOn_be4eb777_wcrn":"最后修改时间","modalcontainer_3075_dgmomglyjyzyzfromt_TextBox/momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x/placeHolder":"","modalcontainer_3075_dgmomglyjyzyzfromt_button-add":"新增","modalcontainer_3075_dgmomglyjyzyzfromt_button-edit":"编辑","modalcontainer_3075_dgmomglyjyzyzfromt_root-component":"","modalcontainer_3075_dgmomglyjyzyzfromt_root-layout":"","modalcontainer_3075_dgmomglyjyzyzfromt_page-header":"","modalcontainer_3075_dgmomglyjyzyzfromt_header-nav":"","modalcontainer_3075_dgmomglyjyzyzfromt_header-title-container":"","modalcontainer_3075_dgmomglyjyzyzfromt_page-header-title":"","modalcontainer_3075_dgmomglyjyzyzfromt_title":"作业组管理维护","modalcontainer_3075_dgmomglyjyzyzfromt_page-header-toolbar":"","modalcontainer_3075_dgmomglyjyzyzfromt_button-save":"保存","modalcontainer_3075_dgmomglyjyzyzfromt_button-cancel":"取消","modalcontainer_3075_dgmomglyjyzyzfromt_main-container":"","modalcontainer_3075_dgmomglyjyzyzfromt_like-card-container":"","modalcontainer_3075_dgmomglyjyzyzfromt_basic-form-component-ref":"","modalcontainer_3075_dgmomglyjyzyzfromt_basic-form-component":"","modalcontainer_3075_dgmomglyjyzyzfromt_basic-form-section":"","modalcontainer_3075_dgmomglyjyzyzfromt_Section/basic-form-section/mainTitle":"基本信息","modalcontainer_3075_dgmomglyjyzyzfromt_Section/basic-form-section/subTitle":"","modalcontainer_3075_dgmomglyjyzyzfromt_basic-form-layout":"","modalcontainer_3075_dgmomglyjyzyzfromt_momJobGroupCode_4f9e0ddc_w42k":"作业组编码","modalcontainer_3075_dgmomglyjyzyzfromt_TextBox/momJobGroupCode_4f9e0ddc_w42k/placeHolder":"","modalcontainer_3075_dgmomglyjyzyzfromt_momJobGroupName_42353551_gla2":"作业组名称","modalcontainer_3075_dgmomglyjyzyzfromt_TextBox/momJobGroupName_42353551_gla2/placeHolder":"","modalcontainer_3075_dgmomglyjyzyzfromt_momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x":"工厂名称","modalcontainer_3075_dgmomglyjyzyzfromt_LookupEdit/momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x/placeHolder":"","modalcontainer_3075_dgmomglyjyzyzfromt_LookupEdit/momFactoryName_MomFactoryName_MomFactoryName_301bb8ad_fi1x/dialogTitle":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyzzjgzyz-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglyjyzyzfromz/" + langCode + ".json";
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
