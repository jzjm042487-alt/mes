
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglhqywgzx-front/dgmomglhqyyddzblist/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momMcscz_efff0c9f_p59c":"母材实测值","GridField/momMcscz_efff0c9f_p59c/editor/momMcscz_efff0c9f_ihex":"母材实测值","GridField/momMcscz_efff0c9f_p59c/editor/TextBox/momMcscz_efff0c9f_ihex/placeHolder":"","momMcpjz_d52e4416_4ofu":"母材平均值","GridField/momMcpjz_d52e4416_4ofu/editor/momMcpjz_d52e4416_xzml":"母材平均值","GridField/momMcpjz_d52e4416_4ofu/editor/TextBox/momMcpjz_d52e4416_xzml/placeHolder":"","momPartNo_c5da1faa_h8id":"部件号","GridField/momPartNo_c5da1faa_h8id/editor/momPartNo_c5da1faa_3gi5":"部件号","GridField/momPartNo_c5da1faa_h8id/editor/TextBox/momPartNo_c5da1faa_3gi5/placeHolder":"","QueryScheme/query-scheme-nvo5/c5da1faa-533e-49e7-a8cc-ff8ab7b60f13":"部件号","QueryScheme/query-scheme-nvo5/c5da1faa-533e-49e7-a8cc-ff8ab7b60f13/placeHolder":"","root-component":"","root-layout":"","query-scheme-container-nvo5":"","Section/query-scheme-container-nvo5/mainTitle":"","Section/query-scheme-container-nvo5/subTitle":"","query-scheme-nvo5":"默认筛选方案","QueryScheme/query-scheme-nvo5/filterText":"筛选","QueryScheme/query-scheme-nvo5/f81267d5-cc54-47a9-bedd-380a8488fb84":"材质规格","QueryScheme/query-scheme-nvo5/f81267d5-cc54-47a9-bedd-380a8488fb84/placeHolder":"","QueryScheme/query-scheme-nvo5/efff0c9f-b866-40c8-9b13-c6cef70577a8":"母材实测值HB","QueryScheme/query-scheme-nvo5/efff0c9f-b866-40c8-9b13-c6cef70577a8/placeHolder":"","QueryScheme/query-scheme-nvo5/d52e4416-c87e-4c05-8fab-4f61a048c2c4":"母材平均值HB","QueryScheme/query-scheme-nvo5/d52e4416-c87e-4c05-8fab-4f61a048c2c4/placeHolder":"","QueryScheme/query-scheme-nvo5/67080233-9883-4100-b686-34689f954657":"修正值","QueryScheme/query-scheme-nvo5/67080233-9883-4100-b686-34689f954657/placeHolder":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"硬度对照列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momMaterial_f81267d5_9t90":"材质规格","GridField/momMaterial_f81267d5_9t90/editor/momMaterial_f81267d5_vn7n":"材质规格","GridField/momMaterial_f81267d5_9t90/editor/TextBox/momMaterial_f81267d5_vn7n/placeHolder":"","momMcscz1_efff0c9f_httx":"母材实测值HB","GridField/momMcscz1_efff0c9f_httx/editor/momMcscz1_efff0c9f_0z6b":"母材实测值HB","GridField/momMcscz1_efff0c9f_httx/editor/TextBox/momMcscz1_efff0c9f_0z6b/placeHolder":"","momMcpjz1_d52e4416_8j75":"母材平均值HB","GridField/momMcpjz1_d52e4416_8j75/editor/momMcpjz1_d52e4416_jdy8":"母材平均值HB","GridField/momMcpjz1_d52e4416_8j75/editor/TextBox/momMcpjz1_d52e4416_jdy8/placeHolder":"","momMcscz2_893c2bfe_xc2t":"母材实测值HBHLD","GridField/momMcscz2_893c2bfe_xc2t/editor/momMcscz2_893c2bfe_2ihl":"母材实测值HBHLD","GridField/momMcscz2_893c2bfe_xc2t/editor/TextBox/momMcscz2_893c2bfe_2ihl/placeHolder":"","momMcpjz2_9afe0333_hg30":"母材平均值HBHLD","GridField/momMcpjz2_9afe0333_hg30/editor/momMcpjz2_9afe0333_wuum":"母材平均值HBHLD","GridField/momMcpjz2_9afe0333_hg30/editor/TextBox/momMcpjz2_9afe0333_wuum/placeHolder":"","momCorrectedValue_67080233_rjay":"修正值","GridField/momCorrectedValue_67080233_rjay/editor/momCorrectedValue_67080233_15p0":"修正值","GridField/momCorrectedValue_67080233_rjay/editor/TextBox/momCorrectedValue_67080233_15p0/placeHolder":""}};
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
          const versionKey = "dgmomglhqyyddzblist/" + langCode + ".json";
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
