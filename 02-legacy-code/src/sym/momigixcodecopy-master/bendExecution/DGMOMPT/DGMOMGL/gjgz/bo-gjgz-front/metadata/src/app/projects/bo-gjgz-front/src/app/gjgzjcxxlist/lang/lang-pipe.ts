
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-gjgz-front/gjgzjcxxlist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momWorkShopId_927c7b97_yu1n":"车间信息","GridField/momWorkShopId_927c7b97_yu1n/editor/momWorkShopId_927c7b97_yy3c":"车间信息","GridField/momWorkShopId_927c7b97_yu1n/editor/TextBox/momWorkShopId_927c7b97_yy3c/placeHolder":"","GridField/momMaterialType_a76e6180_6qqk/editor/momMaterialType_a76e6180_fxwj":"物料类型","GridField/momMaterialType_a76e6180_6qqk/editor/TextBox/momMaterialType_a76e6180_fxwj/placeHolder":"","root-component":"","root-layout":"","query-scheme-container-5ey1":"","Section/query-scheme-container-5ey1/mainTitle":"","Section/query-scheme-container-5ey1/subTitle":"","query-scheme-5ey1":"默认筛选方案","QueryScheme/query-scheme-5ey1/filterText":"筛选","QueryScheme/query-scheme-5ey1/d97eb4f7-b16b-449a-8f88-12c44b10d2d6":"物料编码/图号","QueryScheme/query-scheme-5ey1/d97eb4f7-b16b-449a-8f88-12c44b10d2d6/placeHolder":"","QueryScheme/query-scheme-5ey1/5fa67ed6-e399-4444-9b75-a4709250baf5":"物料名称","QueryScheme/query-scheme-5ey1/5fa67ed6-e399-4444-9b75-a4709250baf5/placeHolder":"","QueryScheme/query-scheme-5ey1/a76e6180-cb9f-4cd2-937e-2d412f022b39":"物料类型","QueryScheme/query-scheme-5ey1/a76e6180-cb9f-4cd2-937e-2d412f022b39/placeHolder":"","QueryScheme/query-scheme-5ey1/3171d19a-d765-42e5-ae67-208d9aeca948":"型号/规格","QueryScheme/query-scheme-5ey1/3171d19a-d765-42e5-ae67-208d9aeca948/placeHolder":"","QueryScheme/query-scheme-5ey1/59aaac3d-8e67-4944-ab65-4aa7e46d84b9":"规格","QueryScheme/query-scheme-5ey1/59aaac3d-8e67-4944-ab65-4aa7e46d84b9/placeHolder":"","QueryScheme/query-scheme-5ey1/4e8c28a9-9435-4228-a231-350690f1b542":"分类","QueryScheme/query-scheme-5ey1/4e8c28a9-9435-4228-a231-350690f1b542/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工具工装基础信息","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterialCode_d97eb4f7_8p9x":"物料编码/图号","GridField/momMaterialCode_d97eb4f7_8p9x/editor/momMaterialCode_d97eb4f7_asqn":"物料编码/图号","GridField/momMaterialCode_d97eb4f7_8p9x/editor/TextBox/momMaterialCode_d97eb4f7_asqn/placeHolder":"","momMaterialName_5fa67ed6_p355":"物料名称","GridField/momMaterialName_5fa67ed6_p355/editor/momMaterialName_5fa67ed6_ghkd":"物料名称","GridField/momMaterialName_5fa67ed6_p355/editor/TextBox/momMaterialName_5fa67ed6_ghkd/placeHolder":"","momMaterialType_a76e6180_6qqk":"物料类型","GridField/momMaterialType_a76e6180_6qqk/enumData/工具":"工具","GridField/momMaterialType_a76e6180_6qqk/enumData/工装":"工装","GridField/momMaterialType_a76e6180_6qqk/enumData/劳保":"劳保","momTypeNew_6487e3e4_qmij":"类型","GridField/momTypeNew_6487e3e4_qmij/enumData/0":"工具工装","GridField/momTypeNew_6487e3e4_qmij/enumData/1":"劳保","momModelNumber_3171d19a_0nhx":"型号","GridField/momModelNumber_3171d19a_0nhx/editor/momModelNumber_3171d19a_e9ly":"型号","GridField/momModelNumber_3171d19a_0nhx/editor/TextBox/momModelNumber_3171d19a_e9ly/placeHolder":"","momSpecification_59aaac3d_v2q8":"规格","GridField/momSpecification_59aaac3d_v2q8/editor/momSpecification_59aaac3d_vhec":"规格","GridField/momSpecification_59aaac3d_v2q8/editor/TextBox/momSpecification_59aaac3d_vhec/placeHolder":"","momType_4e8c28a9_v8b8":"分类","GridField/momType_4e8c28a9_v8b8/editor/momType_4e8c28a9_hwts":"分类","GridField/momType_4e8c28a9_v8b8/editor/TextBox/momType_4e8c28a9_hwts/placeHolder":"","momUnit_21ca7509_we51":"单位","GridField/momUnit_21ca7509_we51/editor/momUnit_21ca7509_uqkl":"单位","GridField/momUnit_21ca7509_we51/editor/TextBox/momUnit_21ca7509_uqkl/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-gjgz-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "gjgzjcxxlist/" + langCode + ".json";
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
