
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglsymgxtqq-front/blgxtqqcard/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_78023d79_jll2/editor/TextBox/momMaterialnew_MomMaterialnew_MomMaterialQuality_78023d79_p2in/placeHolder":"","momMaterialnew_MomMaterialnew_MomMaterialQuality_78023d79_jll2":"材质","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_78023d79_jll2/editor/momMaterialnew_MomMaterialnew_MomMaterialQuality_78023d79_p2in":"材质","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_78023d79_jll2/editor/LookupEdit/momMaterialnew_MomMaterialnew_MomMaterialQuality_78023d79_p2in/placeHolder":"","GridField/momMaterialnew_MomMaterialnew_MomMaterialQuality_78023d79_jll2/editor/LookupEdit/momMaterialnew_MomMaterialnew_MomMaterialQuality_78023d79_p2in/dialogTitle":"","momMaterialnew_7d0d90d2_sbba":"材质","GridField/momMaterialnew_7d0d90d2_sbba/editor/momMaterialnew_7d0d90d2_hdab":"材质","GridField/momMaterialnew_7d0d90d2_sbba/editor/TextBox/momMaterialnew_7d0d90d2_hdab/placeHolder":"","GridField/momMaterialnew_100ec832_igam/editor/TextBox/momMaterialnew_100ec832_b7bd/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"备料工序提前期维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-09k9":"批量编辑","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_3e65b8ef_rkg1":"线别","GridField/momLineType_3e65b8ef_rkg1/enumData/0":"自动线","GridField/momLineType_3e65b8ef_rkg1/enumData/1":"手工线","momMaterialnew_100ec832_igam":"材质","GridField/momMaterialnew_100ec832_igam/editor/momMaterialnew_100ec832_b7bd":"材质","GridField/momMaterialnew_100ec832_igam/editor/LookupEdit/momMaterialnew_100ec832_b7bd/placeHolder":"","GridField/momMaterialnew_100ec832_igam/editor/LookupEdit/momMaterialnew_100ec832_b7bd/dialogTitle":"","momLowerLimitWallThickness_6e8722dc_7xcq":"壁厚下限值","GridField/momLowerLimitWallThickness_6e8722dc_7xcq/editor/momLowerLimitWallThickness_6e8722dc_zw0k":"壁厚下限值","GridField/momLowerLimitWallThickness_6e8722dc_7xcq/editor/NumberSpinner/momLowerLimitWallThickness_6e8722dc_zw0k/placeHolder":"","momLowerLimitOperator_dba98923_wuk1":"壁厚下限值比较符","GridField/momLowerLimitOperator_dba98923_wuk1/enumData/0":">","GridField/momLowerLimitOperator_dba98923_wuk1/enumData/1":"≥","momUpperLimitWallThickness_e554b42f_1ryh":"壁厚上限值","GridField/momUpperLimitWallThickness_e554b42f_1ryh/editor/momUpperLimitWallThickness_e554b42f_xuec":"壁厚上限值","GridField/momUpperLimitWallThickness_e554b42f_1ryh/editor/NumberSpinner/momUpperLimitWallThickness_e554b42f_xuec/placeHolder":"","momUpperLimitOperator_f3ad564b_cqg9":"壁厚上限值比较符","GridField/momUpperLimitOperator_f3ad564b_cqg9/enumData/0":"<","GridField/momUpperLimitOperator_f3ad564b_cqg9/enumData/1":"≤","momLeadTime_da10b4b4_hmz6":"提前期(h)","GridField/momLeadTime_da10b4b4_hmz6/editor/momLeadTime_da10b4b4_3rug":"提前期(h)","GridField/momLeadTime_da10b4b4_hmz6/editor/NumberSpinner/momLeadTime_da10b4b4_3rug/placeHolder":""}};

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
          const versionKey = "blgxtqqcard/" + langCode + ".json";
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
