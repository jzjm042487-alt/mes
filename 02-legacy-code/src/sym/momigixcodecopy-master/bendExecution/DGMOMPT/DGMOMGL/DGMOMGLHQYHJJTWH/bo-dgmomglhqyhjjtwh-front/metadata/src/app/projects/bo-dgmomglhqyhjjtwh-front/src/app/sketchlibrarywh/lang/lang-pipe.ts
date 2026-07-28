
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjjtwh-front/sketchlibrarywh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/diagramFile_Image_dc6f11fa_k7le/placeHolder":"","diagramFile_Image_dc6f11fa_k7le":"图片","Image/diagramFile_Image_dc6f11fa_k7le/alt":"","Image/diagramFileUP_FileName_614d99de_c63v/alt":"","diagramFileUP_FileName_614d99de_c63v":"附件名称","TextBox/diagramFileUP_FileName_614d99de_c63v/placeHolder":"","diagramFiles_FileName_a2d3bc9a_8j5k":"附件名称","TextBox/diagramFiles_FileName_a2d3bc9a_8j5k/placeHolder":"","diagramFileUP_FileSize_614d99de_gt9j":"附件大小","NumberSpinner/diagramFileUP_FileSize_614d99de_gt9j/placeHolder":"","diagramFileUP_FileCreateTime_614d99de_0u02":"附件上传时间","DateBox/diagramFileUP_FileCreateTime_614d99de_0u02/placeHolder":"","diagramFileUP_AttachmentId_614d99de_5an2":"附件Id","TextBox/diagramFileUP_AttachmentId_614d99de_5an2/placeHolder":"","diagramFiles_AttachmentId_a2d3bc9a_df0g":"附件Id","TextBox/diagramFiles_AttachmentId_a2d3bc9a_df0g/placeHolder":"","diagramFiles_FileName_a2d3bc9a_sk1h":"附件名称","TextBox/diagramFiles_FileName_a2d3bc9a_sk1h/placeHolder":"","diagramFiles_FileSize_a2d3bc9a_j1cw":"附件大小","NumberSpinner/diagramFiles_FileSize_a2d3bc9a_j1cw/placeHolder":"","diagramFiles_FileCreateTime_a2d3bc9a_hnv8":"附件上传时间","DateBox/diagramFiles_FileCreateTime_a2d3bc9a_hnv8/placeHolder":"","diagramFileimg_612c70ee_qiuz":"简图图片","TextBox/diagramFileimg_612c70ee_qiuz/placeHolder":"","diagramFiles_AttachmentId_a2d3bc9a_9lr9":"附件Id","TextBox/diagramFiles_AttachmentId_a2d3bc9a_9lr9/placeHolder":"","diagramFiles_FileCreateTime_a2d3bc9a_q6k3":"附件上传时间","DateBox/diagramFiles_FileCreateTime_a2d3bc9a_q6k3/placeHolder":"","diagramFiles_FileName_a2d3bc9a_saa4":"附件名称","TextBox/diagramFiles_FileName_a2d3bc9a_saa4/placeHolder":"","diagramFiles_FileSize_a2d3bc9a_zf7i":"附件大小","NumberSpinner/diagramFiles_FileSize_a2d3bc9a_zf7i/placeHolder":"","diagramFiles_AttachmentId_a2d3bc9a_n7gt":"附件Id","TextBox/diagramFiles_AttachmentId_a2d3bc9a_n7gt/placeHolder":"","diagramFiles_FileName_a2d3bc9a_pa39":"附件名称","TextBox/diagramFiles_FileName_a2d3bc9a_pa39/placeHolder":"","diagramFiles_FileSize_a2d3bc9a_fwfq":"附件大小","NumberSpinner/diagramFiles_FileSize_a2d3bc9a_fwfq/placeHolder":"","diagramFiles_FileCreateTime_a2d3bc9a_0n5n":"附件上传时间","DateBox/diagramFiles_FileCreateTime_a2d3bc9a_0n5n/placeHolder":"","diagramFileimg 612c70ee_qftv":"","diaimg_Image_62b23b94_00ng":"图片","Image/diaimg_Image_62b23b94_00ng/alt":"","EnumField/isEnteringGinseng_49511a82_zkr6/placeHolder":"","EnumField/isEnteringGinseng_49511a82_zkr6/enumData/0":"true","EnumField/isEnteringGinseng_49511a82_zkr6/enumData/1":"false","isEnteringGinseng_49511a82_zkr6":"是否入参","RadioGroup/isEnteringGinseng_49511a82_zkr6/0":"true","RadioGroup/isEnteringGinseng_49511a82_zkr6/1":"false","diagramFileimg_612c70ee_qftv":"简图图片","TextBox/diagramFileimg_612c70ee_qftv/placeHolder":"","isEnteringGinseng_49511a82_qonx":"是否入参","RadioGroup/isEnteringGinseng_49511a82_qonx/0":"是","RadioGroup/isEnteringGinseng_49511a82_qonx/1":"否","momISendVal_458ff765_aa2w":"是否传值","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"简图图库维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","toolBarItem-oyko":"上传","basic-form-component-ref":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","diagramName_98038a1b_iqq8":"简图名称","TextBox/diagramName_98038a1b_iqq8/placeHolder":"","diagramCode_4bd9ff31_0y87":"简图编号","TextBox/diagramCode_4bd9ff31_0y87/placeHolder":"","momTemplateValue_9675dfd8_1t0c":"模板取值","RadioGroup/momTemplateValue_9675dfd8_1t0c/1":"是","RadioGroup/momTemplateValue_9675dfd8_1t0c/0":"否","diagramFileUP_AttachmentId_614d99de_ylwp":"附件Id","TextBox/diagramFileUP_AttachmentId_614d99de_ylwp/placeHolder":"","diagramFileUP_FileName_614d99de_dq2r":"附件名称","TextBox/diagramFileUP_FileName_614d99de_dq2r/placeHolder":"","diagramFileUP_FileSize_614d99de_kley":"附件大小","NumberSpinner/diagramFileUP_FileSize_614d99de_kley/placeHolder":"","diagramFileUP_FileCreateTime_614d99de_aheu":"附件上传时间","DateBox/diagramFileUP_FileCreateTime_614d99de_aheu/placeHolder":"","header-image":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyhjjtwh-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "sketchlibrarywh/" + langCode + ".json";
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
