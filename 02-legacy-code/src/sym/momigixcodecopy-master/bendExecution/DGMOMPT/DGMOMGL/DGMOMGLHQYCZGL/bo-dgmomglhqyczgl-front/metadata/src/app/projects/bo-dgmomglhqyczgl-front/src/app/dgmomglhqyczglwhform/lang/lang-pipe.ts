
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyczgl-front/dgmomglhqyczglwhform/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momMaterialPage_fc693282_w4h8/placeHolder":"","TextBox/momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj/placeHolder":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"材质管理维护表单","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momMaterialPage_fc693282_w4h8":"材料分类","LookupEdit/momMaterialPage_fc693282_w4h8/placeHolder":"","LookupEdit/momMaterialPage_fc693282_w4h8/dialogTitle":"","momMaterialType_641f9b58_kkel":"材料类型","EnumField/momMaterialType_641f9b58_kkel/placeHolder":"","EnumField/momMaterialType_641f9b58_kkel/enumData/0":"合金钢","EnumField/momMaterialType_641f9b58_kkel/enumData/1":"非合金钢","momMaterialQuality_2acf8892_9bl9":"材质","TextBox/momMaterialQuality_2acf8892_9bl9/placeHolder":"","momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj":"所属车间","LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj/placeHolder":"","LookupEdit/momWorkshop_MomWorkshop_MomFactoryName_d3fb4bd9_rbcj/dialogTitle":"","momMark_c343704b_1ibd":"牌号","TextBox/momMark_c343704b_1ibd/placeHolder":"","momSpecifiCations_b656f7af_jzt5":"规格","TextBox/momSpecifiCations_b656f7af_jzt5/placeHolder":"","momGroove_0a79c11d_8x9z":"坡口","TextBox/momGroove_0a79c11d_8x9z/placeHolder":"","momYTHMaterial_4edd080e_c42i":"一体化材质","TextBox/momYTHMaterial_4edd080e_c42i/placeHolder":"","momIsYDCheck_db38b8bd_b2nb":"是否硬度检测","RadioGroup/momIsYDCheck_db38b8bd_b2nb/0":"否","RadioGroup/momIsYDCheck_db38b8bd_b2nb/1":"是","momHardnessTop_a3e00ce0_gbme":"硬度值上限","NumberSpinner/momHardnessTop_a3e00ce0_gbme/placeHolder":"","momHardnessBot_2badfb44_g1ec":"硬度值下限","NumberSpinner/momHardnessBot_2badfb44_g1ec/placeHolder":"","momHardnessBc_05d80b4e_u4ku":"硬度补偿值","NumberSpinner/momHardnessBc_05d80b4e_u4ku/placeHolder":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyczgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqyczglwhform/" + langCode + ".json";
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
