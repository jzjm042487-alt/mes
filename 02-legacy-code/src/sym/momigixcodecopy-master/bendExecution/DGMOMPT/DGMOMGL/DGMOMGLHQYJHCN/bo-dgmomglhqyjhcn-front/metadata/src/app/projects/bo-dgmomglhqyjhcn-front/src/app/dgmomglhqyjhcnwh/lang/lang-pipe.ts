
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyjhcn-front/dgmomglhqyjhcnwh/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"toolBarItem-u5lc":"编辑单条数据","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"机焊产能维护","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momLineType_ce4683b5_5zqh":"线别","GridField/momLineType_ce4683b5_5zqh/enumData/0":"自动线","GridField/momLineType_ce4683b5_5zqh/enumData/1":"手工线","momProcessingType_02dfcae1_4zu4":"加工类别","GridField/momProcessingType_02dfcae1_4zu4/enumData/0":"机焊","GridField/momProcessingType_02dfcae1_4zu4/enumData/1":"手氩","momLowerLimitWallThickness_1d47f770_8txt":"壁厚下限值","GridField/momLowerLimitWallThickness_1d47f770_8txt/editor/momLowerLimitWallThickness_1d47f770_lxos":"壁厚下限值","GridField/momLowerLimitWallThickness_1d47f770_8txt/editor/NumberSpinner/momLowerLimitWallThickness_1d47f770_lxos/placeHolder":"","momLowerLimitOperator_00df7da8_494k":"下限值比较符","GridField/momLowerLimitOperator_00df7da8_494k/enumData/0":"＞","GridField/momLowerLimitOperator_00df7da8_494k/enumData/1":"≥","momUpperLimitWallThickness_53a2ae9e_xu5v":"壁厚上限值","GridField/momUpperLimitWallThickness_53a2ae9e_xu5v/editor/momUpperLimitWallThickness_53a2ae9e_hpdi":"壁厚上限值","GridField/momUpperLimitWallThickness_53a2ae9e_xu5v/editor/NumberSpinner/momUpperLimitWallThickness_53a2ae9e_hpdi/placeHolder":"","momUpperLimitOperator_5376893f_2y57":"上限值比较符","GridField/momUpperLimitOperator_5376893f_2y57/enumData/0":"＜","GridField/momUpperLimitOperator_5376893f_2y57/enumData/1":"≤","momRangeLower_bb861a7d_8kou":"外径范围下限","GridField/momRangeLower_bb861a7d_8kou/editor/momRangeLower_bb861a7d_6lj4":"外径范围下限","GridField/momRangeLower_bb861a7d_8kou/editor/NumberSpinner/momRangeLower_bb861a7d_6lj4/placeHolder":"","momRangeUpperOperator_f501f3d7_qnpo":"外径范围上限符","GridField/momRangeUpperOperator_f501f3d7_qnpo/enumData/0":"<","GridField/momRangeUpperOperator_f501f3d7_qnpo/enumData/1":"≤","momRangeUpper_c0e0cd2a_4y8x":"外径范围上限","GridField/momRangeUpper_c0e0cd2a_4y8x/editor/momRangeUpper_c0e0cd2a_mgzi":"外径范围上限","GridField/momRangeUpper_c0e0cd2a_4y8x/editor/NumberSpinner/momRangeUpper_c0e0cd2a_mgzi/placeHolder":"","momRangeLowerOperator_fb1fc7ae_kt19":"外径范围下限符","GridField/momRangeLowerOperator_fb1fc7ae_kt19/enumData/0":">","GridField/momRangeLowerOperator_fb1fc7ae_kt19/enumData/1":"≥","momHeadNumber_20ddec46_vlmx":"头数","GridField/momHeadNumber_20ddec46_vlmx/editor/momHeadNumber_20ddec46_i77y":"头数","GridField/momHeadNumber_20ddec46_vlmx/editor/NumberSpinner/momHeadNumber_20ddec46_i77y/placeHolder":"","momSingleHeadWeldTime_0d0be479_d90r":"单头焊接时间","GridField/momSingleHeadWeldTime_0d0be479_d90r/editor/momSingleHeadWeldTime_0d0be479_xd9n":"单头焊接时间","GridField/momSingleHeadWeldTime_0d0be479_d90r/editor/NumberSpinner/momSingleHeadWeldTime_0d0be479_xd9n/placeHolder":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqyjhcn-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "dgmomglhqyjhcnwh/" + langCode + ".json";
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
