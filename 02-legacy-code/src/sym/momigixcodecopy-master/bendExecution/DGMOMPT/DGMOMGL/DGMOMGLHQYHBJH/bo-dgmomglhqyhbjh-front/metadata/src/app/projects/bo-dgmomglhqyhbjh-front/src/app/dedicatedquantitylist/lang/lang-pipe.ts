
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhbjh-front/dedicatedquantitylist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/cc8cff6c-5a95-43d0-a289-cc4735c44f18":"ID","QueryScheme/query-scheme-1/cc8cff6c-5a95-43d0-a289-cc4735c44f18/placeHolder":"","QueryScheme/query-scheme-1/d64b00c7-564e-4425-a2e1-398c5ff4b3d8":"工号","QueryScheme/query-scheme-1/d64b00c7-564e-4425-a2e1-398c5ff4b3d8/placeHolder":"","QueryScheme/query-scheme-1/283f3332-d6c1-426d-9e60-54157b506869":"部件图号","QueryScheme/query-scheme-1/283f3332-d6c1-426d-9e60-54157b506869/placeHolder":"","QueryScheme/query-scheme-1/4470aded-5a00-4189-a0cd-813a53b0c7b6":"物料名称","QueryScheme/query-scheme-1/4470aded-5a00-4189-a0cd-813a53b0c7b6/placeHolder":"","QueryScheme/query-scheme-1/dc134b23-8640-40d3-9b13-cb463cc70098":"牌号","QueryScheme/query-scheme-1/dc134b23-8640-40d3-9b13-cb463cc70098/placeHolder":"","QueryScheme/query-scheme-1/eb499b28-23ed-4c9c-a05a-aa9f8a7ab755":"规格","QueryScheme/query-scheme-1/eb499b28-23ed-4c9c-a05a-aa9f8a7ab755/placeHolder":"","QueryScheme/query-scheme-1/0d3f4042-67c8-4b49-8ead-d9ecddd6c0c7":"数量","QueryScheme/query-scheme-1/0d3f4042-67c8-4b49-8ead-d9ecddd6c0c7/placeHolder":"","query-scheme-container-h4rg":"","Section/query-scheme-container-h4rg/mainTitle":"","Section/query-scheme-container-h4rg/subTitle":"","query-scheme-h4rg":"默认筛选方案","QueryScheme/query-scheme-h4rg/filterText":"筛选","QueryScheme/query-scheme-h4rg/d64b00c7-564e-4425-a2e1-398c5ff4b3d8":"工号","QueryScheme/query-scheme-h4rg/d64b00c7-564e-4425-a2e1-398c5ff4b3d8/placeHolder":"","QueryScheme/query-scheme-h4rg/1f626a49-f390-43bc-9d13-2110cbd3ef63":"仓库ID","QueryScheme/query-scheme-h4rg/1f626a49-f390-43bc-9d13-2110cbd3ef63/placeHolder":"","QueryScheme/query-scheme-h4rg/c6a34b89-59a9-470f-b177-298783098da4":"物料ID","QueryScheme/query-scheme-h4rg/c6a34b89-59a9-470f-b177-298783098da4/placeHolder":"","page-header2":"","header-nav2":"","page-header-toolbar2":"","title":"专用数量列表","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","toolBarItem-kel5":"关闭","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momJobNumber_d64b00c7_r660":"工号","momPartDrawingNumber_283f3332_cppk":"部件图号","momMaterialName_4470aded_0ik7":"物料名称","momBrand_dc134b23_8ut7":"牌号","momSpecifications_eb499b28_z561":"规格","momNumber_0d3f4042_yzcp":"数量"}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhbjh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dedicatedquantitylist/" + langCode + ".json";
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
