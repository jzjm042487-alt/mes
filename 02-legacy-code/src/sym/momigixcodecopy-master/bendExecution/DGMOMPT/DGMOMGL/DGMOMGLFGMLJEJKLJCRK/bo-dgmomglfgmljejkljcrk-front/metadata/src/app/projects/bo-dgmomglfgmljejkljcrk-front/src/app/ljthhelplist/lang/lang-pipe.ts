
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/ljthhelplist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momNumber_29aaecca_e1f9":"数量","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8":"ID","QueryScheme/query-scheme-1/0ce71e7b-b6c5-49e2-b281-cc52d66b4dc8/placeHolder":"","QueryScheme/query-scheme-1/4e9b5cb2-1867-4075-9098-af6fc46bdc00":"零件图号","QueryScheme/query-scheme-1/4e9b5cb2-1867-4075-9098-af6fc46bdc00/placeHolder":"","QueryScheme/query-scheme-1/96ff9ce9-ef35-4c09-bb99-4130d9b2663a":"工艺路线","QueryScheme/query-scheme-1/96ff9ce9-ef35-4c09-bb99-4130d9b2663a/placeHolder":"","QueryScheme/query-scheme-1/bb236412-e365-40d4-8b69-f3500ab7204e":"零件编码","QueryScheme/query-scheme-1/bb236412-e365-40d4-8b69-f3500ab7204e/placeHolder":"","QueryScheme/query-scheme-1/bc36ada7-e5d0-4a8a-8b86-f97c63331eb1":"零件名称","QueryScheme/query-scheme-1/bc36ada7-e5d0-4a8a-8b86-f97c63331eb1/placeHolder":"","QueryScheme/query-scheme-1/3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5":"零件规格","QueryScheme/query-scheme-1/3fb80bc9-1f13-4aa1-bd34-82e7a4191ef5/placeHolder":"","QueryScheme/query-scheme-1/1da6dfac-4cd2-4fda-9757-51ccb403c6d5":"零件数量","QueryScheme/query-scheme-1/1da6dfac-4cd2-4fda-9757-51ccb403c6d5/placeHolder":"","QueryScheme/query-scheme-1/86594f87-9be8-46c7-8db3-5a6a485feac3":"材料","QueryScheme/query-scheme-1/86594f87-9be8-46c7-8db3-5a6a485feac3/placeHolder":"","QueryScheme/query-scheme-1/8eb00ac2-243e-4501-a6ce-9f492f8c0d34":"重量","QueryScheme/query-scheme-1/8eb00ac2-243e-4501-a6ce-9f492f8c0d34/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"零件帮助列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","toolBarItem-plgq":"确定","toolBarItem-zej2":"按钮","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","partDrawingNumber_4e9b5cb2_vp3t":"零件图号","partDrawingName_bc36ada7_dxmh":"零件名称","momMaterial_86594f87_1uh9":"材料","partSpecifications_3fb80bc9_3hwx":"零件规格","partNumber_1da6dfac_mxn6":"零件数量","processRouteLine_96ff9ce9_je36":"工艺路线","partDrawingCode_bb236412_iybk":"零件编码"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "ljthhelplist/" + langCode + ".json";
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
