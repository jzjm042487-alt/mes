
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-gjgz-front/toolwaitdataview/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","page-layout":"","page-container":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"工具工装待处理数据查看","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","basic-form-component-ref":"","footer-buttons":"","button-approve":"提交","button-cancel-approve":"取消提交","button-save":"保存","button-cancel":"取消","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"填报信息","Section/basic-form-section/subTitle":"","basic-form-layout":"","momReplaceReturnState_f2bb595e_vurs":"更换还回状态","EnumField/momReplaceReturnState_f2bb595e_vurs/placeHolder":"","EnumField/momReplaceReturnState_f2bb595e_vurs/enumData/0":"更换","EnumField/momReplaceReturnState_f2bb595e_vurs/enumData/1":"归还","EnumField/momReplaceReturnState_f2bb595e_vurs/enumData/2":"报废","momToolinaId_MomToolinaId_MomMaterialCode_bfec280d_y962":"物料编码/图号","TextBox/momToolinaId_MomToolinaId_MomMaterialCode_bfec280d_y962/placeHolder":"","momToolinaId_MomToolinaId_MomMaterialName_4ea218e6_02pl":"物料名称","TextBox/momToolinaId_MomToolinaId_MomMaterialName_4ea218e6_02pl/placeHolder":"","momToolinaId_MomToolinaId_MomMaterialType_ebe2e1c4_ahj1":"物料类型","TextBox/momToolinaId_MomToolinaId_MomMaterialType_ebe2e1c4_ahj1/placeHolder":"","momToolinaId_MomToolinaId_MomModelNumber_4d247ebd_zu61":"型号","TextBox/momToolinaId_MomToolinaId_MomModelNumber_4d247ebd_zu61/placeHolder":"","momToolinaId_MomToolinaId_MomSpecification_30bc5514_05as":"规格","TextBox/momToolinaId_MomToolinaId_MomSpecification_30bc5514_05as/placeHolder":"","momToolinaId_MomToolinaId_MomType_3a2a3509_qew9":"分类","TextBox/momToolinaId_MomToolinaId_MomType_3a2a3509_qew9/placeHolder":"","momToolinaId_MomToolinaId_MomUnit_4839f393_hrbs":"单位","TextBox/momToolinaId_MomToolinaId_MomUnit_4839f393_hrbs/placeHolder":"","momCreateEdit_LastChangedBy_9901c6fc_zj53":"最后修改人","TextBox/momCreateEdit_LastChangedBy_9901c6fc_zj53/placeHolder":"","momReplacementTime_b623e712_xvrz":"更换时间","DateBox/momReplacementTime_b623e712_xvrz/placeHolder":"","momReplacement_1d3d87f2_lpgc":"更换人（库管）","TextBox/momReplacement_1d3d87f2_lpgc/placeHolder":"","momReplaceReason_80ed5890_28yu":"更换原因","TextBox/momReplaceReason_80ed5890_28yu/placeHolder":"","momReturnTime_beaad287_04kf":"预计还回时间","DateBox/momReturnTime_beaad287_04kf/placeHolder":"","momNumber_3aade9bf_v0ct":"更换/还回数量","NumberSpinner/momNumber_3aade9bf_v0ct/placeHolder":"","momRealReturnTime_6a9ebd8b_t2vu":"实际还回时间","DateBox/momRealReturnTime_6a9ebd8b_t2vu/placeHolder":"","momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_082be7c3_dwh9":"库区名称","TextBox/momReservoirAreaId_MomReservoirAreaId_MomReservoirAreaName_082be7c3_dwh9/placeHolder":"","momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation_3089657c_7r5j":"货位","TextBox/momGoodSalLocationId_MomGoodSalLocationId_MomGoodsAllocation_3089657c_7r5j/placeHolder":"","momProcessUser_MomProcessUser_Name_508b26f9_ffa1":"名称","TextBox/momProcessUser_MomProcessUser_Name_508b26f9_ffa1/placeHolder":""}};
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
          const versionKey = "toolwaitdataview/" + langCode + ".json";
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
