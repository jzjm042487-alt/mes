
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/bbgxtqqlist/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momMaterialnew_7d0d90d2_qpkt":"材质","momMaterialnew_a2ce37cf_qnu7":"材质","QueryScheme/query-scheme-1/7d0d90d2-1655-4576-aafc-e7297284735c":"材质","QueryScheme/query-scheme-1/7d0d90d2-1655-4576-aafc-e7297284735c/placeHolder":"","QueryScheme/query-scheme-1/a5a3724a-f0c5-4cee-ab07-c643c5dd13fa":"主键","QueryScheme/query-scheme-1/a5a3724a-f0c5-4cee-ab07-c643c5dd13fa/placeHolder":"","QueryScheme/query-scheme-1/cb7800d8-3e2a-470b-b85d-8f1d47dcc129":"材质","QueryScheme/query-scheme-1/cb7800d8-3e2a-470b-b85d-8f1d47dcc129/placeHolder":"","momMaterialnew_MomMaterialnew_MomMaterialQuality_cb7800d8_00hx":"材质","momUpperLimitWallThickness_062061ee_p2u9":"壁厚上限值","momLowerLimitWallThickness_7fe0cad5_4lfb":"壁厚下限值","momUpperLimitOperator_dea65357_bqoi":"壁厚上限值比较符","GridField/momUpperLimitOperator_dea65357_bqoi/enumData/0":"<","GridField/momUpperLimitOperator_dea65357_bqoi/enumData/1":"≤","momLowerLimitOperator_cd3124f8_atkt":"壁厚下限值比较符","GridField/momLowerLimitOperator_cd3124f8_atkt/enumData/0":">","GridField/momLowerLimitOperator_cd3124f8_atkt/enumData/1":"≥","root-component":"","root-layout":"","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/7b9a1d1b-bbb6-4963-a22b-68e1fedf30d8":"主键","QueryScheme/query-scheme-1/7b9a1d1b-bbb6-4963-a22b-68e1fedf30d8/placeHolder":"","QueryScheme/query-scheme-1/b794c7e2-96bd-413b-ba6a-b5432e501a6f":"版本","QueryScheme/query-scheme-1/b794c7e2-96bd-413b-ba6a-b5432e501a6f/placeHolder":"","QueryScheme/query-scheme-1/fa0d31c9-630a-4eac-a1c3-fa0b1ce53d70":"线别","QueryScheme/query-scheme-1/fa0d31c9-630a-4eac-a1c3-fa0b1ce53d70/placeHolder":"","QueryScheme/query-scheme-1/fa0d31c9-630a-4eac-a1c3-fa0b1ce53d70/control/enumValues/0":"自动线","QueryScheme/query-scheme-1/fa0d31c9-630a-4eac-a1c3-fa0b1ce53d70/control/enumValues/1":"手工线","QueryScheme/query-scheme-1/062061ee-19c3-485d-bc7a-f249aa7f6534":"壁厚范围","QueryScheme/query-scheme-1/062061ee-19c3-485d-bc7a-f249aa7f6534/placeHolder":"","QueryScheme/query-scheme-1/7fe0cad5-4aad-4c03-aa54-5e7da4c1f9a8":"壁厚下限值","QueryScheme/query-scheme-1/7fe0cad5-4aad-4c03-aa54-5e7da4c1f9a8/placeHolder":"","QueryScheme/query-scheme-1/dea65357-5b30-4003-ba72-fae6be2d778f":"壁厚上限值比较符","QueryScheme/query-scheme-1/dea65357-5b30-4003-ba72-fae6be2d778f/placeHolder":"","QueryScheme/query-scheme-1/dea65357-5b30-4003-ba72-fae6be2d778f/control/enumValues/0":"<","QueryScheme/query-scheme-1/dea65357-5b30-4003-ba72-fae6be2d778f/control/enumValues/1":"≤","QueryScheme/query-scheme-1/cd3124f8-b6ae-4786-b111-dc70ba2c1e9a":"壁厚下限值比较符","QueryScheme/query-scheme-1/cd3124f8-b6ae-4786-b111-dc70ba2c1e9a/placeHolder":"","QueryScheme/query-scheme-1/cd3124f8-b6ae-4786-b111-dc70ba2c1e9a/control/enumValues/0":">","QueryScheme/query-scheme-1/cd3124f8-b6ae-4786-b111-dc70ba2c1e9a/control/enumValues/1":"≥","QueryScheme/query-scheme-1/71434fb2-8c1b-4ac5-b487-fcd24d3dfe1c":"提前期(h)","QueryScheme/query-scheme-1/71434fb2-8c1b-4ac5-b487-fcd24d3dfe1c/placeHolder":"","QueryScheme/query-scheme-1/c3215502-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/c3215502-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/c3215502-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/c3215502-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/c3215502-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/c3215502-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/c3215502-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/c3215502-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/a2ce37cf-9c89-4ae3-8438-d4c7e1c8d131":"材质","QueryScheme/query-scheme-1/a2ce37cf-9c89-4ae3-8438-d4c7e1c8d131/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"备料工序提前期","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","data-grid-component-ref":"","modalcontainer_2372":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_fa0d31c9_ep30":"线别","GridField/momLineType_fa0d31c9_ep30/enumData/0":"自动线","GridField/momLineType_fa0d31c9_ep30/enumData/1":"手工线","momMaterialnew_a2ce37cf_3hvi":"材质","momWallThickrange_4adfc7ea_9maj":"壁厚范围","momLeadTime_71434fb2_92l7":"提前期(h)","momCreateEdit_CreatedBy_c3215502_1cb7":"创建人","momCreateEdit_CreatedOn_c3215502_9zvw":"创建时间","momCreateEdit_LastChangedBy_c3215502_u15j":"最后修改人","momCreateEdit_LastChangedOn_c3215502_8a5h":"最后修改时间"}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "bbgxtqqlist/" + langCode + ".json";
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
