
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/dgmomglsymxzrylist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momLoginPerson_4b582c81_5yb2/editor/TextBox/momLoginPerson_4b582c81_nli8/placeHolder":"","momLoginPersonId_0a3c3138_xe08":"登录人Id","GridField/momLoginPersonId_0a3c3138_xe08/editor/momLoginPersonId_0a3c3138_zs6y":"登录人Id","GridField/momLoginPersonId_0a3c3138_xe08/editor/TextBox/momLoginPersonId_0a3c3138_zs6y/placeHolder":"","GridField/momCollaborator_3f195b92_5dly/editor/TextBox/momCollaborator_3f195b92_ogn7/placeHolder":"","momCollaboratorId_1e7a8816_neoj":"协作人员Id","GridField/momCollaboratorId_1e7a8816_neoj/editor/momCollaboratorId_1e7a8816_2aho":"协作人员Id","GridField/momCollaboratorId_1e7a8816_neoj/editor/TextBox/momCollaboratorId_1e7a8816_2aho/placeHolder":"","QueryScheme/query-scheme-1xdb/0a3c3138-fb85-4cbc-84ca-8fd1d18fd9f5":"登录人Id","QueryScheme/query-scheme-1xdb/0a3c3138-fb85-4cbc-84ca-8fd1d18fd9f5/placeHolder":"","root-component":"","root-layout":"","query-scheme-container-1xdb":"","Section/query-scheme-container-1xdb/mainTitle":"","Section/query-scheme-container-1xdb/subTitle":"","query-scheme-1xdb":"默认筛选方案","QueryScheme/query-scheme-1xdb/filterText":"筛选","QueryScheme/query-scheme-1xdb/4b582c81-d8bd-4f56-bd72-2f38f5a8c73a":"登录人","QueryScheme/query-scheme-1xdb/4b582c81-d8bd-4f56-bd72-2f38f5a8c73a/placeHolder":"","QueryScheme/query-scheme-1xdb/3f195b92-30a6-4648-a119-b976a7994be6":"协作人员名称","QueryScheme/query-scheme-1xdb/3f195b92-30a6-4648-a119-b976a7994be6/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"协作人员列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLoginPerson_4b582c81_5yb2":"登录人","GridField/momLoginPerson_4b582c81_5yb2/editor/momLoginPerson_4b582c81_nli8":"登录人","GridField/momLoginPerson_4b582c81_5yb2/editor/LookupEdit/momLoginPerson_4b582c81_nli8/placeHolder":"","GridField/momLoginPerson_4b582c81_5yb2/editor/LookupEdit/momLoginPerson_4b582c81_nli8/dialogTitle":"","momCollaborator_3f195b92_5dly":"协作人员名称","GridField/momCollaborator_3f195b92_5dly/editor/momCollaborator_3f195b92_ogn7":"协作人员名称","GridField/momCollaborator_3f195b92_5dly/editor/LookupEdit/momCollaborator_3f195b92_ogn7/placeHolder":"","GridField/momCollaborator_3f195b92_5dly/editor/LookupEdit/momCollaborator_3f195b92_ogn7/dialogTitle":"","momCreateEdit_CreatedBy_8c4aedcb_waxs":"创建人","GridField/momCreateEdit_CreatedBy_8c4aedcb_waxs/editor/momCreateEdit_CreatedBy_8c4aedcb_mgx5":"创建人","GridField/momCreateEdit_CreatedBy_8c4aedcb_waxs/editor/TextBox/momCreateEdit_CreatedBy_8c4aedcb_mgx5/placeHolder":"","momCreateEdit_CreatedOn_8c4aedcb_kad2":"创建时间","GridField/momCreateEdit_CreatedOn_8c4aedcb_kad2/editor/momCreateEdit_CreatedOn_8c4aedcb_cnh4":"创建时间","GridField/momCreateEdit_CreatedOn_8c4aedcb_kad2/editor/DateBox/momCreateEdit_CreatedOn_8c4aedcb_cnh4/placeHolder":"","momCreateEdit_LastChangedBy_8c4aedcb_ui5b":"最后修改人","GridField/momCreateEdit_LastChangedBy_8c4aedcb_ui5b/editor/momCreateEdit_LastChangedBy_8c4aedcb_naat":"最后修改人","GridField/momCreateEdit_LastChangedBy_8c4aedcb_ui5b/editor/TextBox/momCreateEdit_LastChangedBy_8c4aedcb_naat/placeHolder":"","momCreateEdit_LastChangedOn_8c4aedcb_17uy":"最后修改时间","GridField/momCreateEdit_LastChangedOn_8c4aedcb_17uy/editor/momCreateEdit_LastChangedOn_8c4aedcb_2dva":"最后修改时间","GridField/momCreateEdit_LastChangedOn_8c4aedcb_17uy/editor/DateBox/momCreateEdit_LastChangedOn_8c4aedcb_2dva/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglsymxzrylist/" + langCode + ".json";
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
