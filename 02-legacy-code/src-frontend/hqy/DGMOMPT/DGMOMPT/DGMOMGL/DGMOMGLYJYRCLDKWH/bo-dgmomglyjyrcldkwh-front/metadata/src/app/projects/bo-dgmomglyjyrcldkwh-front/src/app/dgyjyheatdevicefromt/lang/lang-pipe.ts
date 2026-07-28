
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/dgyjyheatdevicefromt/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-add":"新增","button-edit":"编辑","button-approve":"提交审批","button-cancel-approve":"取消提交审批","TextBox/momEquipment_b0af8dfa_86bo/placeHolder":"","momInstallationSitePlace_74fe379e_papf":"安装位置","TextBox/momInstallationSitePlace_74fe379e_papf/placeHolder":"","momLationSiteJob_e98f0990_xb5w":"工作中心","TextBox/momLationSiteJob_e98f0990_xb5w/placeHolder":"","TextBox/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/placeHolder":"","TextBox/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/placeHolder":"","momEquipment_b0af8dfa_86bo":"炉型","EnumField/momEquipment_b0af8dfa_86bo/placeHolder":"","EnumField/momEquipment_b0af8dfa_86bo/enumData/0":"正火","EnumField/momEquipment_b0af8dfa_86bo/enumData/1":"淬火","EnumField/momEquipment_b0af8dfa_86bo/enumData/2":"回火","EnumField/momEquipment_b0af8dfa_86bo/enumData/3":"退火","LookupEdit/momEquipmentSize_a3453a22_5vln/placeHolder":"","LookupEdit/momEquipmentSize_a3453a22_5vln/dialogTitle":"","TextBox/momBy10_654e9973_fylp/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"热处理设备维护","page-header-toolbar":"","button-save":"保存","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"基本信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momEquipmentNumber_b5dcc878_ajv3":"设备编号","TextBox/momEquipmentNumber_b5dcc878_ajv3/placeHolder":"","momEquipmentName_92359b1f_hqez":"设备名称","TextBox/momEquipmentName_92359b1f_hqez/placeHolder":"","momBy10_654e9973_fylp":"炉型","LookupEdit/momBy10_654e9973_fylp/placeHolder":"","LookupEdit/momBy10_654e9973_fylp/dialogTitle":"","momEquipmentSize_a3453a22_5vln":"炉型尺寸","TextBox/momEquipmentSize_a3453a22_5vln/placeHolder":"","momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4":"工作中心","LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/placeHolder":"","LookupEdit/momLationSiteJob_MomLationSiteJob_MomWorkCenterName_535c139c_1th4/dialogTitle":"","momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla":"安装位置","LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/placeHolder":"","LookupEdit/momInstallationSitePlace_MomInstallationSitePlace_MomTeamName_dea56771_9sla/dialogTitle":"","momHeatLength_03b6c777_o2ru":"热处理长度","NumberSpinner/momHeatLength_03b6c777_o2ru/placeHolder":"","momHeatHeight_5e30170b_jn5f":"热处理高度","NumberSpinner/momHeatHeight_5e30170b_jn5f/placeHolder":"","momHeatWidth_4b0c944d_pcl3":"热处理宽度","NumberSpinner/momHeatWidth_4b0c944d_pcl3/placeHolder":"","momMaxiWeighing_8ceb0ab2_xfas":"最大可承重","NumberSpinner/momMaxiWeighing_8ceb0ab2_xfas/placeHolder":"","momRemarks_1d5e26d8_t62p":"备注","MultiTextBox/momRemarks_1d5e26d8_t62p/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglyjyrcldkwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgyjyheatdevicefromt/" + langCode + ".json";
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
