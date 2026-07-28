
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/userconnectcard/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"usergroup_5c00c442_4ydj":"用户分组","orgIdPath_52aa7ca0_siwy":"隶属单位","title":"系统用户带组织crad","QueryScheme/query-scheme-1/c6198e60-3760-44a5-9b02-bb7afc9b0c0c":"ID","QueryScheme/query-scheme-1/c6198e60-3760-44a5-9b02-bb7afc9b0c0c/placeHolder":"","QueryScheme/query-scheme-1/5c00c442-084f-4e6c-9e7f-cae1a08f86a9":"用户分组","QueryScheme/query-scheme-1/5c00c442-084f-4e6c-9e7f-cae1a08f86a9/placeHolder":"","QueryScheme/query-scheme-1/5afca21a-7feb-4462-85d6-e2ec9ab51da4":"系统组织","QueryScheme/query-scheme-1/5afca21a-7feb-4462-85d6-e2ec9ab51da4/placeHolder":"","QueryScheme/query-scheme-1/074651bd-d580-4cab-8809-51f3d2ecfbd4":"内码","QueryScheme/query-scheme-1/074651bd-d580-4cab-8809-51f3d2ecfbd4/placeHolder":"","QueryScheme/query-scheme-1/08333ed5-60d1-4c63-b2ee-9a1a37847aff":"用户编号","QueryScheme/query-scheme-1/08333ed5-60d1-4c63-b2ee-9a1a37847aff/placeHolder":"","QueryScheme/query-scheme-1/fa4236e4-9611-44b0-9b5c-02f8f62ee01e":"组织名称","QueryScheme/query-scheme-1/fa4236e4-9611-44b0-9b5c-02f8f62ee01e/placeHolder":"","QueryScheme/query-scheme-1/8b7e3dff-eafa-4318-9b84-ead30f30daa6":"租户","QueryScheme/query-scheme-1/8b7e3dff-eafa-4318-9b84-ead30f30daa6/placeHolder":"","QueryScheme/query-scheme-1/8d068d1f-f353-4c69-9d9b-5830c51d682b":"用户密级","QueryScheme/query-scheme-1/8d068d1f-f353-4c69-9d9b-5830c51d682b/placeHolder":"","QueryScheme/query-scheme-1/15bbfd8a-b325-464e-9f2b-3938d14e5140":"用户类型","QueryScheme/query-scheme-1/15bbfd8a-b325-464e-9f2b-3938d14e5140/placeHolder":"","QueryScheme/query-scheme-1/aa87f738-3603-4478-aceb-9b26a0720270":"最后登录时间","QueryScheme/query-scheme-1/aa87f738-3603-4478-aceb-9b26a0720270/placeHolder":"","QueryScheme/query-scheme-1/52aa7ca0-d495-49d5-b8e3-aec47d06f034":"隶属单位","QueryScheme/query-scheme-1/52aa7ca0-d495-49d5-b8e3-aec47d06f034/placeHolder":"","QueryScheme/query-scheme-1/c7506c99-adc6-4260-9bb8-0c11cfbf569f":"创建时间","QueryScheme/query-scheme-1/c7506c99-adc6-4260-9bb8-0c11cfbf569f/placeHolder":"","QueryScheme/query-scheme-1/9f41ca66-25f1-44c1-bff8-46142338bad1":"最后修改人","QueryScheme/query-scheme-1/9f41ca66-25f1-44c1-bff8-46142338bad1/placeHolder":"","QueryScheme/query-scheme-1/1f602a22-83a4-4214-bce4-69da2e8dbb6b":"最后修改时间","QueryScheme/query-scheme-1/1f602a22-83a4-4214-bce4-69da2e8dbb6b/placeHolder":"","QueryScheme/query-scheme-1/75810d04-0e67-4c17-a692-5358c1385a4d":"性别","QueryScheme/query-scheme-1/75810d04-0e67-4c17-a692-5358c1385a4d/placeHolder":"","QueryScheme/query-scheme-1/1d31945c-aa9d-4f54-ac55-144026a1d190":"排序码","QueryScheme/query-scheme-1/1d31945c-aa9d-4f54-ac55-144026a1d190/placeHolder":"","sysorgid_sysorgid_name_fa4236e4_tmlt":"组织名称","topGroup_b340e4eb_efh4":"父分组","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/61a848ed-978d-4be9-8ecd-427d4a9466e0":"编号","QueryScheme/query-scheme-1/61a848ed-978d-4be9-8ecd-427d4a9466e0/placeHolder":"","QueryScheme/query-scheme-1/0dc0b2e1-bb05-4f18-a7ae-0f770b3fdb80":"名称","QueryScheme/query-scheme-1/0dc0b2e1-bb05-4f18-a7ae-0f770b3fdb80/placeHolder":"","QueryScheme/query-scheme-1/b340e4eb-a700-4128-930a-8a1458580b3a":"父分组","QueryScheme/query-scheme-1/b340e4eb-a700-4128-930a-8a1458580b3a/placeHolder":"","QueryScheme/query-scheme-1/36f1ba3b-f477-4da9-9fcd-1a21e6c1635d":"当前分组","QueryScheme/query-scheme-1/36f1ba3b-f477-4da9-9fcd-1a21e6c1635d/placeHolder":"","QueryScheme/query-scheme-1/db8e5d83-c34a-4d3b-be43-ec68aeda735d":"组织岗位名称","QueryScheme/query-scheme-1/db8e5d83-c34a-4d3b-be43-ec68aeda735d/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","toolBarItem-tw7d":"确认关联","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","code_61a848ed_548t":"用户编号","name_0dc0b2e1_g6n9":"用户名称","curGroup_36f1ba3b_ihyv":"当前分组","orgName_db8e5d83_wvw3":"组织岗位名称"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqysymbzgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "userconnectcard/" + langCode + ".json";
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
