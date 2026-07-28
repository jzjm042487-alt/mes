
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyblcn-front/dgmomglhqyblcnlist/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"momWallThicknessRange_7c31044c_16xo":"壁厚范围","query-scheme-section":"","Section/query-scheme-section/mainTitle":"主标题","Section/query-scheme-section/subTitle":"","query-scheme-1":"默认筛选方案","QueryScheme/query-scheme-1/filterText":"筛选","QueryScheme/query-scheme-1/b6012558-7484-44d1-a848-9d34156c0122":"主键","QueryScheme/query-scheme-1/b6012558-7484-44d1-a848-9d34156c0122/placeHolder":"","QueryScheme/query-scheme-1/b0d35f62-64ec-4bfd-9dde-06af79d02a5d":"版本","QueryScheme/query-scheme-1/b0d35f62-64ec-4bfd-9dde-06af79d02a5d/placeHolder":"","QueryScheme/query-scheme-1/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc":"材质","QueryScheme/query-scheme-1/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/placeHolder":"","QueryScheme/query-scheme-1/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/0":"SA-213TP310HCbN","QueryScheme/query-scheme-1/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/1":"SA-213TP347H","QueryScheme/query-scheme-1/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/2":"SA-213S30432","QueryScheme/query-scheme-1/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/3":"SA-213TP304HFG","QueryScheme/query-scheme-1/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/4":"SA-213T91","QueryScheme/query-scheme-1/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/5":"SA-213T92","QueryScheme/query-scheme-1/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/6":"12Cr1MoVG","QueryScheme/query-scheme-1/de3ac294-2c50-4233-96d0-f1997a5d264b":"壁厚下限值","QueryScheme/query-scheme-1/de3ac294-2c50-4233-96d0-f1997a5d264b/placeHolder":"","QueryScheme/query-scheme-1/644e1ed9-2923-4de2-81bf-0221dbfbba02":"下限值比较符","QueryScheme/query-scheme-1/644e1ed9-2923-4de2-81bf-0221dbfbba02/placeHolder":"","QueryScheme/query-scheme-1/644e1ed9-2923-4de2-81bf-0221dbfbba02/control/enumValues/0":">","QueryScheme/query-scheme-1/644e1ed9-2923-4de2-81bf-0221dbfbba02/control/enumValues/1":"≥","QueryScheme/query-scheme-1/446344f9-e049-41d8-bd31-efbecf6ed895":"壁厚上限值","QueryScheme/query-scheme-1/446344f9-e049-41d8-bd31-efbecf6ed895/placeHolder":"","QueryScheme/query-scheme-1/4b3f5cff-3b4b-420c-a9e6-8a1ebdff9fba":"上限值比较符","QueryScheme/query-scheme-1/4b3f5cff-3b4b-420c-a9e6-8a1ebdff9fba/placeHolder":"","QueryScheme/query-scheme-1/4b3f5cff-3b4b-420c-a9e6-8a1ebdff9fba/control/enumValues/0":"<","QueryScheme/query-scheme-1/4b3f5cff-3b4b-420c-a9e6-8a1ebdff9fba/control/enumValues/1":"≤","QueryScheme/query-scheme-1/6a478298-4ad1-4fe6-89de-479fea8f04e2":"单根加工时间（s）","QueryScheme/query-scheme-1/6a478298-4ad1-4fe6-89de-479fea8f04e2/placeHolder":"","QueryScheme/query-scheme-1/bbc42633-bc87-49a8-a54f-097c5ceddc6e":"数据状态","QueryScheme/query-scheme-1/bbc42633-bc87-49a8-a54f-097c5ceddc6e/placeHolder":"","QueryScheme/query-scheme-1/bbc42633-bc87-49a8-a54f-097c5ceddc6e/control/enumValues/true":"true","QueryScheme/query-scheme-1/bbc42633-bc87-49a8-a54f-097c5ceddc6e/control/enumValues/false":"false","QueryScheme/query-scheme-1/0b2d673d-cbd0-415b-b9b5-2dd85c02e3d8":"创建人","QueryScheme/query-scheme-1/0b2d673d-cbd0-415b-b9b5-2dd85c02e3d8/placeHolder":"","QueryScheme/query-scheme-1/0b2d673d-1961-459e-8e08-c613ea144d1c":"创建时间","QueryScheme/query-scheme-1/0b2d673d-1961-459e-8e08-c613ea144d1c/placeHolder":"","QueryScheme/query-scheme-1/0b2d673d-db7d-4441-a911-2d11ca7e8a44":"最后修改人","QueryScheme/query-scheme-1/0b2d673d-db7d-4441-a911-2d11ca7e8a44/placeHolder":"","QueryScheme/query-scheme-1/0b2d673d-495b-4f29-a8fa-30644dd72fe6":"最后修改时间","QueryScheme/query-scheme-1/0b2d673d-495b-4f29-a8fa-30644dd72fe6/placeHolder":"","QueryScheme/query-scheme-1/7c31044c-b377-4861-bfc2-a522d2cd8794":"壁厚范围","QueryScheme/query-scheme-1/7c31044c-b377-4861-bfc2-a522d2cd8794/placeHolder":"","QueryScheme/query-scheme-4grh/7c31044c-b377-4861-bfc2-a522d2cd8794":"壁厚范围","QueryScheme/query-scheme-4grh/7c31044c-b377-4861-bfc2-a522d2cd8794/placeHolder":"","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/0":"SA-213TP310HCbN","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/1":"SA-213TP347H","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/2":"SA-213S30432","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/3":"SA-213TP304HFG","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/4":"SA-213T91","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/5":"SA-213T92","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/6":"12Cr1MoVG","GridField/momMaterial_5b8a00f2_cyy5/enumData/0":"SA-213TP310HCbN","GridField/momMaterial_5b8a00f2_cyy5/enumData/1":"SA-213TP347H","GridField/momMaterial_5b8a00f2_cyy5/enumData/2":"SA-213S30432","GridField/momMaterial_5b8a00f2_cyy5/enumData/3":"SA-213TP304HFG","GridField/momMaterial_5b8a00f2_cyy5/enumData/4":"SA-213T91","GridField/momMaterial_5b8a00f2_cyy5/enumData/5":"SA-213T92","GridField/momMaterial_5b8a00f2_cyy5/enumData/6":"12Cr1MoVG","query-scheme-container-4grh":"","Section/query-scheme-container-4grh/mainTitle":"","Section/query-scheme-container-4grh/subTitle":"","query-scheme-4grh":"默认筛选方案","QueryScheme/query-scheme-4grh/filterText":"筛选","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc":"材质","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/placeHolder":"","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213TP310HCbN":"SA-213TP310HCbN","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213TP347H":"SA-213TP347H","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213S30432":"SA-213S30432","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213TP304HFG":"SA-213TP304HFG","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213T91":"SA-213T91","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213T92":"SA-213T92","QueryScheme/query-scheme-4grh/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/12Cr1MoVG":"12Cr1MoVG","QueryScheme/query-scheme-4grh/de3ac294-2c50-4233-96d0-f1997a5d264b":"壁厚范围","QueryScheme/query-scheme-4grh/de3ac294-2c50-4233-96d0-f1997a5d264b/placeHolder":"","QueryScheme/query-scheme-w7px/7c31044c-b377-4861-bfc2-a522d2cd8794":"壁厚范围","QueryScheme/query-scheme-w7px/7c31044c-b377-4861-bfc2-a522d2cd8794/placeHolder":"","momMaterial_5b8a00f2_cyy5":"材质已弃用)","GridField/momMaterial_5b8a00f2_cyy5/enumData/SA-213TP310HCbN":"SA-213TP310HCbN","GridField/momMaterial_5b8a00f2_cyy5/enumData/SA-213TP347H":"SA-213TP347H","GridField/momMaterial_5b8a00f2_cyy5/enumData/SA-213S30432":"SA-213S30432","GridField/momMaterial_5b8a00f2_cyy5/enumData/SA-213TP304HFG":"SA-213TP304HFG","GridField/momMaterial_5b8a00f2_cyy5/enumData/SA-213T91":"SA-213T91","GridField/momMaterial_5b8a00f2_cyy5/enumData/SA-213T92":"SA-213T92","GridField/momMaterial_5b8a00f2_cyy5/enumData/12Cr1MoVG":"12Cr1MoVG","root-component":"","root-layout":"","query-scheme-container-w7px":"","Section/query-scheme-container-w7px/mainTitle":"","Section/query-scheme-container-w7px/subTitle":"","query-scheme-w7px":"默认筛选方案","QueryScheme/query-scheme-w7px/filterText":"筛选","QueryScheme/query-scheme-w7px/de3ac294-2c50-4233-96d0-f1997a5d264b":"壁厚下限值","QueryScheme/query-scheme-w7px/de3ac294-2c50-4233-96d0-f1997a5d264b/placeHolder":"","QueryScheme/query-scheme-w7px/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc":"材质","QueryScheme/query-scheme-w7px/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/placeHolder":"","QueryScheme/query-scheme-w7px/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213TP310HCbN":"SA-213TP310HCbN","QueryScheme/query-scheme-w7px/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213TP347H":"SA-213TP347H","QueryScheme/query-scheme-w7px/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213S30432":"SA-213S30432","QueryScheme/query-scheme-w7px/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213TP304HFG":"SA-213TP304HFG","QueryScheme/query-scheme-w7px/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213T91":"SA-213T91","QueryScheme/query-scheme-w7px/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213T92":"SA-213T92","QueryScheme/query-scheme-w7px/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/12Cr1MoVG":"12Cr1MoVG","QueryScheme/query-scheme-w7px/5b8a00f2-fca9-4682-bfda-bb1bcac6d1dc/control/enumValues/SA-213T91type1":"SA-213T91type1","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"备料产能列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-view":"查看","button-delete":"删除","page-main":"","modalcontainer_1896":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_ad4372d9_r1ni":"线别","GridField/momLineType_ad4372d9_r1ni/enumData/0":"自动线","GridField/momLineType_ad4372d9_r1ni/enumData/1":"手工线","momProcessingType_a6fe8c52_1gdo":"加工类别","GridField/momProcessingType_a6fe8c52_1gdo/enumData/0":"切管","GridField/momProcessingType_a6fe8c52_1gdo/enumData/1":"倒角","GridField/momProcessingType_a6fe8c52_1gdo/enumData/2":"磨光","momMaterialnew_MomMaterialnew_MomMaterialQuality_991374c5_1z33":"材质","momWallThicknessRange_7c31044c_63bs":"壁厚范围","momSingleProcessingTime_6a478298_lmjp":"单根加工时间（s）","momCapacity_38c9981c_7ink":"备料线能力（根）","momCreateEdit_CreatedBy_0b2d673d_w4bv":"创建人","momCreateEdit_CreatedOn_0b2d673d_fdz6":"创建时间","momCreateEdit_LastChangedBy_0b2d673d_qi9e":"更新人","momCreateEdit_LastChangedOn_0b2d673d_f500":"更新时间","momMaterialnew_aa363bc2_jbs9":"材质"}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyblcn-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqyblcnlist/" + langCode + ".json";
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
