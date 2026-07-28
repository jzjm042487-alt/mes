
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyxtsjgcjm-front/dgmomhqymgglist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","query-scheme-container-9x71":"","Section/query-scheme-container-9x71/mainTitle":"","Section/query-scheme-container-9x71/subTitle":"","query-scheme-9x71":"默认筛选方案","QueryScheme/query-scheme-9x71/filterText":"筛选","QueryScheme/query-scheme-9x71/8c0b78a4-2ba7-4a00-9f02-4004c7d6a3bb":"名称","QueryScheme/query-scheme-9x71/8c0b78a4-2ba7-4a00-9f02-4004c7d6a3bb/placeHolder":"","QueryScheme/query-scheme-9x71/7683fc3d-f8d9-4053-bc5c-820b6ab850fb":"图号","QueryScheme/query-scheme-9x71/7683fc3d-f8d9-4053-bc5c-820b6ab850fb/placeHolder":"","QueryScheme/query-scheme-9x71/faddfbd6-aa6a-47c8-9daf-aef37d899573":"收录日期","QueryScheme/query-scheme-9x71/faddfbd6-aa6a-47c8-9daf-aef37d899573/placeHolder":"","QueryScheme/query-scheme-9x71/250c8845-ee75-4424-8e30-bbea15ceea85":"联用设备","QueryScheme/query-scheme-9x71/250c8845-ee75-4424-8e30-bbea15ceea85/placeHolder":"","QueryScheme/query-scheme-9x71/250c8845-ee75-4424-8e30-bbea15ceea85/control/enumValues/0":"长管一线","QueryScheme/query-scheme-9x71/250c8845-ee75-4424-8e30-bbea15ceea85/control/enumValues/1":"长管二线","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"模具管理","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-1tdw":"批量编辑","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momTemplateName_8c0b78a4_6wlm":"名称","GridField/momTemplateName_8c0b78a4_6wlm/editor/momTemplateName_8c0b78a4_3wsd":"名称","GridField/momTemplateName_8c0b78a4_6wlm/editor/TextBox/momTemplateName_8c0b78a4_3wsd/placeHolder":"","momDrawingNumber_7683fc3d_6z1i":"图号","GridField/momDrawingNumber_7683fc3d_6z1i/editor/momDrawingNumber_7683fc3d_tpzn":"图号","GridField/momDrawingNumber_7683fc3d_6z1i/editor/TextBox/momDrawingNumber_7683fc3d_tpzn/placeHolder":"","momContent_86d17110_z76b":"内容说明","GridField/momContent_86d17110_z76b/editor/momContent_86d17110_oyfj":"内容说明","GridField/momContent_86d17110_z76b/editor/TextBox/momContent_86d17110_oyfj/placeHolder":"","momDateInclusion_faddfbd6_cri3":"收录日期","GridField/momDateInclusion_faddfbd6_cri3/editor/momDateInclusion_faddfbd6_5lxw":"收录日期","GridField/momDateInclusion_faddfbd6_cri3/editor/DateBox/momDateInclusion_faddfbd6_5lxw/placeHolder":"","momCombinedEquipment_250c8845_piq7":"联用设备","GridField/momCombinedEquipment_250c8845_piq7/enumData/0":"长管一线","GridField/momCombinedEquipment_250c8845_piq7/enumData/1":"长管二线"}};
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
          const versionKey = "dgmomhqymgglist/" + langCode + ".json";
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
