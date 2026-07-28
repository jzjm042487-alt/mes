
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
  return new TranslateHttpLoader(http, BasePathService.convertPath('/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/partreturnhistory/i18n/'), '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"dgmomljcrkmxsymRemoveButton":"删除","button-add":"新增","button-edit":"编辑","button-save":"保存","momCode_5450bf81_zzjt":"单据编号","TextBox/momCode_5450bf81_zzjt/placeHolder":"","EnumField/momDocumentType_47104feb_5u47/enumData/0":"正常入库","EnumField/momDocumentType_47104feb_5u47/enumData/2":"正常出库","EnumField/momDocumentType_47104feb_5u47/enumData/4":"报损入库","EnumField/momDocumentType_47104feb_5u47/enumData/5":"报溢入库","momHandledBy_MomHandledBy_Name_d85a29a9_uwzt":"经手人","TextBox/momHandledBy_MomHandledBy_Name_d85a29a9_uwzt/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_5eb10db7_w63k":"货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_5eb10db7_w63k/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_5eb10db7_iuxj":"货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_5eb10db7_w63k/editor/TextBox/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_5eb10db7_iuxj/placeHolder":"","root-component":"","root-layout":"","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"退库历史查看","page-header-toolbar":"","button-cancel":"取消","main-container":"","like-card-container":"","basic-form-component-ref":"","detail-container":"","detail-section":"","Section/detail-section/mainTitle":"","Section/detail-section/subTitle":"","detail-tab":"","dgmomljcrkmxsym-tab-page":"零件退库明细","dgmomljcrkmxsym-component-ref":"","dgmomljcrkmxsym-tab-toolbar":"","dgmomljcrkmxsymAddButton":"红冲","basic-form-component":"","basic-form-section":"","Section/basic-form-section/mainTitle":"","Section/basic-form-section/subTitle":"","basic-form-layout":"","momReturnNumber_f6d94b0d_qhd1":"单据编号","TextBox/momReturnNumber_f6d94b0d_qhd1/placeHolder":"","momWarehouseId_MomWarehouseId_MomWarehouseName_4b809263_nmfm":"仓库名称","TextBox/momWarehouseId_MomWarehouseId_MomWarehouseName_4b809263_nmfm/placeHolder":"","momDocumentType_47104feb_5u47":"单据类型","EnumField/momDocumentType_47104feb_5u47/placeHolder":"","EnumField/momDocumentType_47104feb_5u47/enumData/3":"退库","momDocumentTime_fb0a75f4_hv2s":"单据时间","DateBox/momDocumentTime_fb0a75f4_hv2s/placeHolder":"","momHandledBy_MomHandledBy_Name_f0d980f4_wnj1":"经手人","TextBox/momHandledBy_MomHandledBy_Name_f0d980f4_wnj1/placeHolder":"","momProductionPlan_MomProductionPlan_momJobNumber_3db262b4_dhvf":"工号","TextBox/momProductionPlan_MomProductionPlan_momJobNumber_3db262b4_dhvf/placeHolder":"","momProductionPlan_MomProductionPlan_momPartsDrawingNumber_c0d93620_izxx":"部件图号","TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingNumber_c0d93620_izxx/placeHolder":"","momProductionPlan_MomProductionPlan_momPartsDrawingName_945103c4_1veu":"部件名称","TextBox/momProductionPlan_MomProductionPlan_momPartsDrawingName_945103c4_1veu/placeHolder":"","dgmomljcrkmxsym-component":"","dgmomljcrkmxsym-component-layout":"","dataGrid_dgmomljcrkmxsym":"","DataGrid/dataGrid_dgmomljcrkmxsym/lineNumberTitle":"","DataGrid/dataGrid_dgmomljcrkmxsym/OperateEditButton":"编辑","DataGrid/dataGrid_dgmomljcrkmxsym/OperateDeleteButton":"删除","DataGrid/dataGrid_dgmomljcrkmxsym/OperateColumn":"操作","momPartList_MomPartList_CompName_149f83bf_6hev":"零件名称","GridField/momPartList_MomPartList_CompName_149f83bf_6hev/editor/momPartList_MomPartList_CompName_149f83bf_9jzy":"零件名称","GridField/momPartList_MomPartList_CompName_149f83bf_6hev/editor/TextBox/momPartList_MomPartList_CompName_149f83bf_9jzy/placeHolder":"","momPartList_MomPartList_Drawing_a24f8c1a_t1an":"零件图号","GridField/momPartList_MomPartList_Drawing_a24f8c1a_t1an/editor/momPartList_MomPartList_Drawing_a24f8c1a_ert5":"零件图号","GridField/momPartList_MomPartList_Drawing_a24f8c1a_t1an/editor/TextBox/momPartList_MomPartList_Drawing_a24f8c1a_ert5/placeHolder":"","momPartList_MomPartList_Mrl_eac10e66_r4vi":"材料","GridField/momPartList_MomPartList_Mrl_eac10e66_r4vi/editor/momPartList_MomPartList_Mrl_eac10e66_0hbr":"材料","GridField/momPartList_MomPartList_Mrl_eac10e66_r4vi/editor/TextBox/momPartList_MomPartList_Mrl_eac10e66_0hbr/placeHolder":"","momPartList_MomPartList_PlmGuige_91498265_bfi9":"PLM零件规格","GridField/momPartList_MomPartList_PlmGuige_91498265_bfi9/editor/momPartList_MomPartList_PlmGuige_91498265_og3a":"PLM零件规格","GridField/momPartList_MomPartList_PlmGuige_91498265_bfi9/editor/TextBox/momPartList_MomPartList_PlmGuige_91498265_og3a/placeHolder":"","momPartList_MomPartList_RouteLine_c8a3ff43_hv5g":"工艺路线","GridField/momPartList_MomPartList_RouteLine_c8a3ff43_hv5g/editor/momPartList_MomPartList_RouteLine_c8a3ff43_8b1o":"工艺路线","GridField/momPartList_MomPartList_RouteLine_c8a3ff43_hv5g/editor/TextBox/momPartList_MomPartList_RouteLine_c8a3ff43_8b1o/placeHolder":"","momCurrentInventory_fec97d49_mi33":"当前库存","GridField/momCurrentInventory_fec97d49_mi33/editor/momCurrentInventory_fec97d49_b2pb":"当前库存","GridField/momCurrentInventory_fec97d49_mi33/editor/NumberSpinner/momCurrentInventory_fec97d49_b2pb/placeHolder":"","momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_9df4707b_zy8k":"货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_9df4707b_zy8k/editor/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_9df4707b_gpz6":"货位","GridField/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_9df4707b_zy8k/editor/TextBox/momGoodsAllocation_MomGoodsAllocation_MomGoodsAllocation_9df4707b_gpz6/placeHolder":"","momReservoirArea_MomReservoirArea_MomReservoirAreaName_548988ba_3ath":"库区名称","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_548988ba_3ath/editor/momReservoirArea_MomReservoirArea_MomReservoirAreaName_548988ba_bqob":"库区名称","GridField/momReservoirArea_MomReservoirArea_MomReservoirAreaName_548988ba_3ath/editor/TextBox/momReservoirArea_MomReservoirArea_MomReservoirAreaName_548988ba_bqob/placeHolder":"","momNumber_7a168c79_z45s":"退库数量","GridField/momNumber_7a168c79_z45s/editor/momNumber_7a168c79_rap9":"退库数量","GridField/momNumber_7a168c79_z45s/editor/NumberSpinner/momNumber_7a168c79_rap9/placeHolder":"","momBoxNo_62d7d8ea_bc2i":"箱号","GridField/momBoxNo_62d7d8ea_bc2i/editor/momBoxNo_62d7d8ea_249z":"箱号","GridField/momBoxNo_62d7d8ea_bc2i/editor/TextBox/momBoxNo_62d7d8ea_249z/placeHolder":"","momNotes_becb08f6_n6lj":"备注","GridField/momNotes_becb08f6_n6lj/editor/momNotes_becb08f6_5nno":"备注","GridField/momNotes_becb08f6_n6lj/editor/MultiTextBox/momNotes_becb08f6_5nno/placeHolder":""}};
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
      const httpOb = this.http.get(BasePathService.getBasePath() + "/apps/dgmompt/dgmomgl/web/bo-dgmomglfgmljejkljcrk-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "partreturnhistory/" + langCode + ".json";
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
