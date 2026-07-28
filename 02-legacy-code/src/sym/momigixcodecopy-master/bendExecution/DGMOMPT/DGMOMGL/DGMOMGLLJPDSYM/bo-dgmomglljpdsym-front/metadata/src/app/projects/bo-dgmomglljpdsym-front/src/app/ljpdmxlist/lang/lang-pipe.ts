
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglljpdsym-front/ljpdmxlist/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"盘点明细维护列表","page-header-toolbar":"","button-add":"新增","button-edit":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-z6w9":"结束盘点","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_t8jj":"仓库名称","GridField/momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_t8jj/editor/momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_os55":"仓库名称","GridField/momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_t8jj/editor/TextBox/momBBId_MomBBId_MomWarehouseId_MomWarehouseName_a798b4de_os55/placeHolder":"","momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_iobe":"库区名称","GridField/momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_iobe/editor/momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_xz3n":"库区名称","GridField/momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_iobe/editor/TextBox/momBBId_MomBBId_MomReservoirArea_MomReservoirAreaName_9fbb9f5d_xz3n/placeHolder":"","momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_tdyr":"货位","GridField/momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_tdyr/editor/momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_wl6m":"货位","GridField/momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_tdyr/editor/TextBox/momBBId_MomBBId_MomGoodsAllocation_MomGoodsAllocation_a3a5a128_wl6m/placeHolder":"","momBBId_MomBBId_MomJobNumber_69cddfd6_yfgg":"工号","GridField/momBBId_MomBBId_MomJobNumber_69cddfd6_yfgg/editor/momBBId_MomBBId_MomJobNumber_69cddfd6_8xt2":"工号","GridField/momBBId_MomBBId_MomJobNumber_69cddfd6_yfgg/editor/TextBox/momBBId_MomBBId_MomJobNumber_69cddfd6_8xt2/placeHolder":"","momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_8v4x":"部件图号","GridField/momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_8v4x/editor/momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_ub0s":"部件图号","GridField/momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_8v4x/editor/TextBox/momBBId_MomBBId_MomPartDrawingNo_54dfdcc9_ub0s/placeHolder":"","momPartId_MomPartId_Drawing_7d0fce07_kcdj":"图号(零件图)","GridField/momPartId_MomPartId_Drawing_7d0fce07_kcdj/editor/momPartId_MomPartId_Drawing_7d0fce07_t2qv":"图号(零件图)","GridField/momPartId_MomPartId_Drawing_7d0fce07_kcdj/editor/TextBox/momPartId_MomPartId_Drawing_7d0fce07_t2qv/placeHolder":"","momPartId_MomPartId_CompCode_ad7a64d5_a9ry":"零件编码","GridField/momPartId_MomPartId_CompCode_ad7a64d5_a9ry/editor/momPartId_MomPartId_CompCode_ad7a64d5_7nqw":"零件编码","GridField/momPartId_MomPartId_CompCode_ad7a64d5_a9ry/editor/TextBox/momPartId_MomPartId_CompCode_ad7a64d5_7nqw/placeHolder":"","momPartId_MomPartId_CompName_67253280_pbsc":"零件名称","GridField/momPartId_MomPartId_CompName_67253280_pbsc/editor/momPartId_MomPartId_CompName_67253280_3l2w":"零件名称","GridField/momPartId_MomPartId_CompName_67253280_pbsc/editor/TextBox/momPartId_MomPartId_CompName_67253280_3l2w/placeHolder":"","momPartId_MomPartId_Mrl_f10ece2a_z5b2":"材料","GridField/momPartId_MomPartId_Mrl_f10ece2a_z5b2/editor/momPartId_MomPartId_Mrl_f10ece2a_wuqc":"材料","GridField/momPartId_MomPartId_Mrl_f10ece2a_z5b2/editor/TextBox/momPartId_MomPartId_Mrl_f10ece2a_wuqc/placeHolder":"","momPartId_MomPartId_SingleWeight_cf6f08c1_pwxh":"单重","GridField/momPartId_MomPartId_SingleWeight_cf6f08c1_pwxh/editor/momPartId_MomPartId_SingleWeight_cf6f08c1_id6f":"单重","GridField/momPartId_MomPartId_SingleWeight_cf6f08c1_pwxh/editor/TextBox/momPartId_MomPartId_SingleWeight_cf6f08c1_id6f/placeHolder":"","momBBId_MomBBId_CurrentInventory_be890352_jknr":"当前库存","GridField/momBBId_MomBBId_CurrentInventory_be890352_jknr/editor/momBBId_MomBBId_CurrentInventory_be890352_1vz8":"当前库存","GridField/momBBId_MomBBId_CurrentInventory_be890352_jknr/editor/NumberSpinner/momBBId_MomBBId_CurrentInventory_be890352_1vz8/placeHolder":"","momNumber_03909eda_kb6i":"盘点数量","GridField/momNumber_03909eda_kb6i/editor/momNumber_03909eda_qc68":"盘点数量","GridField/momNumber_03909eda_kb6i/editor/NumberSpinner/momNumber_03909eda_qc68/placeHolder":"","momYKNumber_ce617d08_y5ta":"盈亏数","GridField/momYKNumber_ce617d08_y5ta/editor/momYKNumber_ce617d08_7jhw":"盈亏数","GridField/momYKNumber_ce617d08_y5ta/editor/NumberSpinner/momYKNumber_ce617d08_7jhw/placeHolder":"","momEmployee_MomEmployee_Name_5961c0d0_orcj":"操作人","GridField/momEmployee_MomEmployee_Name_5961c0d0_orcj/editor/momEmployee_MomEmployee_Name_5961c0d0_u1gz":"操作人","GridField/momEmployee_MomEmployee_Name_5961c0d0_orcj/editor/TextBox/momEmployee_MomEmployee_Name_5961c0d0_u1gz/placeHolder":"","momBBId_MomBBId_MomBoxNo_4de2f26b_6kk2":"箱号","GridField/momBBId_MomBBId_MomBoxNo_4de2f26b_6kk2/editor/momBBId_MomBBId_MomBoxNo_4de2f26b_mss0":"箱号","GridField/momBBId_MomBBId_MomBoxNo_4de2f26b_6kk2/editor/TextBox/momBBId_MomBBId_MomBoxNo_4de2f26b_mss0/placeHolder":""}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglljpdsym-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "ljpdmxlist/" + langCode + ".json";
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
