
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglsymxtsjsbgl-front/dgmomglhqysbcnxqcard/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"TextBox/momStatisticalDi_2e38df15_rg80/placeHolder":"","TextBox/momWorkOrder_2811bd8e_y3vh/placeHolder":"","TextBox/momInfoMaterial1_da3aa821_4ywv/placeHolder":"","TextBox/momInfoMaterial12_b8bed707_mh06/placeHolder":"","toolBarItem-yks9":"测试","toolBarItem-q1dv":"测试","momMaximumlength1_b7d37bf2_0q0q":"长度上限1","TextBox/momMaximumlength1_b7d37bf2_0q0q/placeHolder":"","momMaximumlength2_8a8ec7ee_mrlf":"长度上限2","TextBox/momMaximumlength2_8a8ec7ee_mrlf/placeHolder":"","momMinimumlength1_8f11d474_lh11":"长度下限1","TextBox/momMinimumlength1_8f11d474_lh11/placeHolder":"","momMinimumlength2_8a9a22d1_okz4":"长度下限2","TextBox/momMinimumlength2_8a9a22d1_okz4/placeHolder":"","root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"设备产能详情维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","mominfoCode_f476b6ee_9bo0":"设备编码","TextBox/mominfoCode_f476b6ee_9bo0/placeHolder":"","momStatisticalDi_2e38df15_rg80":"节拍维度","LookupEdit/momStatisticalDi_2e38df15_rg80/placeHolder":"","LookupEdit/momStatisticalDi_2e38df15_rg80/dialogTitle":"","momInfoName_285cd982_fv9e":"设备名字","TextBox/momInfoName_285cd982_fv9e/placeHolder":"","momWorkOrder_2811bd8e_y3vh":"工序","LookupEdit/momWorkOrder_2811bd8e_y3vh/placeHolder":"","LookupEdit/momWorkOrder_2811bd8e_y3vh/dialogTitle":"","momInfoMaterial1_da3aa821_4ywv":"材质1","LookupEdit/momInfoMaterial1_da3aa821_4ywv/placeHolder":"","LookupEdit/momInfoMaterial1_da3aa821_4ywv/dialogTitle":"","momInfoMaterial12_b8bed707_mh06":"材质2","LookupEdit/momInfoMaterial12_b8bed707_mh06/placeHolder":"","LookupEdit/momInfoMaterial12_b8bed707_mh06/dialogTitle":"","momWalkThickness1UP_617f36c3_l2pw":"壁厚上限1","TextBox/momWalkThickness1UP_617f36c3_l2pw/placeHolder":"","momWalkThickness1_e377a112_ysco":"壁厚下限1","TextBox/momWalkThickness1_e377a112_ysco/placeHolder":"","momWalkThickness2UP_7caec150_pxc0":"壁厚上限2","TextBox/momWalkThickness2UP_7caec150_pxc0/placeHolder":"","momWalkThickness2_fd996985_n6qa":"壁厚下限2","TextBox/momWalkThickness2_fd996985_n6qa/placeHolder":"","momDiameter1UP_b2d66cb8_hfsn":"直径上限1","TextBox/momDiameter1UP_b2d66cb8_hfsn/placeHolder":"","momDiameter1_7b6251fb_5mlw":"直径下限1","TextBox/momDiameter1_7b6251fb_5mlw/placeHolder":"","momDiameter2UP_2d06cc2c_02m4":"直径上限2","TextBox/momDiameter2UP_2d06cc2c_02m4/placeHolder":"","momDiameter2_fe3b44b5_c5kd":"直径下限2","TextBox/momDiameter2_fe3b44b5_c5kd/placeHolder":"","momBendingRa_3f579a9c_isnx":"弯曲半径","TextBox/momBendingRa_3f579a9c_isnx/placeHolder":"","momBendingAn_ad52bc6f_gkwy":"弯曲角度","TextBox/momBendingAn_ad52bc6f_gkwy/placeHolder":"","momTactTime_affb21e2_hv4k":"节拍上下限下限","TextBox/momTactTime_affb21e2_hv4k/placeHolder":"","momTactTimeUP_3e58b40d_0avw":"节拍上下限上限","TextBox/momTactTimeUP_3e58b40d_0avw/placeHolder":"","momMaximumlen1_f8409be9_b8sy":"长度上限1","TextBox/momMaximumlen1_f8409be9_b8sy/placeHolder":"","momMaximumlen2_13cb6ef3_gh8s":"长度上限2","TextBox/momMaximumlen2_13cb6ef3_gh8s/placeHolder":"","momMinimumlen1_2c7308eb_ddbr":"长度下限1","TextBox/momMinimumlen1_2c7308eb_ddbr/placeHolder":"","momMinimumlen2_84772be2_vgag":"长度下限2","TextBox/momMinimumlen2_84772be2_vgag/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglsymxtsjsbgl-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqysbcnxqcard/" + langCode + ".json";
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
