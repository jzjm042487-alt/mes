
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
  return new TranslateHttpLoader(http, '/apps/dgmompt/dgmomgl/web/bo-dgmomglhqybb-front/overduequerysym/i18n/', '.json'+ versionSuffix);
}

export let lang = {"zh-CHS":{"button-edit":"超期检修","momBakingCount_e8d958f1_n78p":"烘焙次数","GridField/momBakingCount_e8d958f1_n78p/editor/momBakingCount_e8d958f1_prfx":"烘焙次数","GridField/momBakingCount_e8d958f1_n78p/editor/NumberSpinner/momBakingCount_e8d958f1_prfx/placeHolder":"","momCreateEdit_LastChangedOn_287d1da4_xjdg":"最后修改时间","GridField/momCreateEdit_LastChangedOn_287d1da4_xjdg/editor/momCreateEdit_LastChangedOn_287d1da4_ipvg":"最后修改时间","GridField/momCreateEdit_LastChangedOn_287d1da4_xjdg/editor/DateBox/momCreateEdit_LastChangedOn_287d1da4_ipvg/placeHolder":"","momBy1_80965f17_jz1g":"备用字段1","GridField/momBy1_80965f17_jz1g/editor/momBy1_80965f17_dz2e":"备用字段1","GridField/momBy1_80965f17_jz1g/editor/TextBox/momBy1_80965f17_dz2e/placeHolder":"","momUpdateTime_712ce480_2wj0":"更新时间","GridField/momUpdateTime_712ce480_2wj0/editor/momUpdateTime_712ce480_alci":"更新时间","GridField/momUpdateTime_712ce480_2wj0/editor/DateBox/momUpdateTime_712ce480_alci/placeHolder":"","momCreateEdit_LastChangedOn_287d1da4_7fnn":"更新时间","GridField/momCreateEdit_LastChangedOn_287d1da4_7fnn/editor/momCreateEdit_LastChangedOn_287d1da4_usmz":"更新时间","GridField/momCreateEdit_LastChangedOn_287d1da4_7fnn/editor/DateBox/momCreateEdit_LastChangedOn_287d1da4_usmz/placeHolder":"","root-component":"","root-layout":"","query-scheme-container-p6n2":"","Section/query-scheme-container-p6n2/mainTitle":"","Section/query-scheme-container-p6n2/subTitle":"","query-scheme-p6n2":"默认筛选方案","QueryScheme/query-scheme-p6n2/filterText":"筛选","QueryScheme/query-scheme-p6n2/2eb6b3a3-c25a-4eda-9522-ac16427a4d08":"物料编码","QueryScheme/query-scheme-p6n2/2eb6b3a3-c25a-4eda-9522-ac16427a4d08/placeHolder":"","QueryScheme/query-scheme-p6n2/cf183cf0-224e-476e-8c4b-117f04f18c18":"物料名称","QueryScheme/query-scheme-p6n2/cf183cf0-224e-476e-8c4b-117f04f18c18/placeHolder":"","QueryScheme/query-scheme-p6n2/afdcd068-f9fe-426c-b775-0d1f88782641":"规格","QueryScheme/query-scheme-p6n2/afdcd068-f9fe-426c-b775-0d1f88782641/placeHolder":"","QueryScheme/query-scheme-p6n2/a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac":"牌号","QueryScheme/query-scheme-p6n2/a0ef7ce2-af8a-4e3a-95ef-5acc0b0341ac/placeHolder":"","QueryScheme/query-scheme-p6n2/1a11aee7-ad53-4a61-9561-108d03f3b583":"检验编码","QueryScheme/query-scheme-p6n2/1a11aee7-ad53-4a61-9561-108d03f3b583/placeHolder":"","QueryScheme/query-scheme-p6n2/b83f5767-52da-4cd9-9ccd-b86a0b85e1cf":"仓库名称","QueryScheme/query-scheme-p6n2/b83f5767-52da-4cd9-9ccd-b86a0b85e1cf/placeHolder":"","QueryScheme/query-scheme-p6n2/66668b04-8aa6-4262-8ea2-939bf223ac18":"超期标识","QueryScheme/query-scheme-p6n2/66668b04-8aa6-4262-8ea2-939bf223ac18/placeHolder":"","QueryScheme/query-scheme-p6n2/66668b04-8aa6-4262-8ea2-939bf223ac18/control/enumValues/0":"未处理","QueryScheme/query-scheme-p6n2/66668b04-8aa6-4262-8ea2-939bf223ac18/control/enumValues/1":"已处理","page-header":"","header-nav":"","header-title-container":"","page-header-title":"","title":"超期查询列表","page-header-toolbar":"","button-add":"新增","toolBarItem-sdn2":"编辑","button-save":"保存","button-cancel":"取消","button-delete":"删除","toolBarItem-adij":"超期标识","page-main":"","data-grid-component-ref":"","data-grid-component":"","data-grid-section":"","Section/data-grid-section/mainTitle":"","Section/data-grid-section/subTitle":"","dataGrid":"","DataGrid/dataGrid/lineNumberTitle":"","DataGrid/dataGrid/OperateEditButton":"编辑","DataGrid/dataGrid/OperateDeleteButton":"删除","DataGrid/dataGrid/OperateColumn":"操作","momWarehouseId_MomWarehouse_MomWarehouseName_b83f5767_qd4e":"仓库名称","GridField/momWarehouseId_MomWarehouse_MomWarehouseName_b83f5767_qd4e/editor/momWarehouseId_MomWarehouse_MomWarehouseName_b83f5767_fh1v":"仓库名称","GridField/momWarehouseId_MomWarehouse_MomWarehouseName_b83f5767_qd4e/editor/TextBox/momWarehouseId_MomWarehouse_MomWarehouseName_b83f5767_fh1v/placeHolder":"","momReservoirAreaId_MomReservoirArea_MomReservoirAreaName_b0a10987_vtqr":"库区名称","GridField/momReservoirAreaId_MomReservoirArea_MomReservoirAreaName_b0a10987_vtqr/editor/momReservoirAreaId_MomReservoirArea_MomReservoirAreaName_b0a10987_zo2c":"库区名称","GridField/momReservoirAreaId_MomReservoirArea_MomReservoirAreaName_b0a10987_vtqr/editor/TextBox/momReservoirAreaId_MomReservoirArea_MomReservoirAreaName_b0a10987_zo2c/placeHolder":"","momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_fff7b72b_f3t3":"货位","GridField/momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_fff7b72b_f3t3/editor/momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_fff7b72b_jyug":"货位","GridField/momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_fff7b72b_f3t3/editor/TextBox/momGoodsAllocationId_MomGoodsAllocation_MomGoodsAllocation_fff7b72b_jyug/placeHolder":"","momMaterialId_MomMaterialId_MomMaterialName_cf183cf0_22wb":"物料名称","GridField/momMaterialId_MomMaterialId_MomMaterialName_cf183cf0_22wb/editor/momMaterialId_MomMaterialId_MomMaterialName_cf183cf0_43zy":"物料名称","GridField/momMaterialId_MomMaterialId_MomMaterialName_cf183cf0_22wb/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialName_cf183cf0_43zy/placeHolder":"","momMaterialId_MomMaterialId_MomMaterialCode_2eb6b3a3_vcbn":"物料编码","GridField/momMaterialId_MomMaterialId_MomMaterialCode_2eb6b3a3_vcbn/editor/momMaterialId_MomMaterialId_MomMaterialCode_2eb6b3a3_fuah":"物料编码","GridField/momMaterialId_MomMaterialId_MomMaterialCode_2eb6b3a3_vcbn/editor/TextBox/momMaterialId_MomMaterialId_MomMaterialCode_2eb6b3a3_fuah/placeHolder":"","momMaterialId_MomMaterialId_MomMark_a0ef7ce2_ngcx":"牌号","GridField/momMaterialId_MomMaterialId_MomMark_a0ef7ce2_ngcx/editor/momMaterialId_MomMaterialId_MomMark_a0ef7ce2_aszm":"牌号","GridField/momMaterialId_MomMaterialId_MomMark_a0ef7ce2_ngcx/editor/TextBox/momMaterialId_MomMaterialId_MomMark_a0ef7ce2_aszm/placeHolder":"","momMaterialId_MomMaterialId_MomSpecifications_afdcd068_pwja":"规格","GridField/momMaterialId_MomMaterialId_MomSpecifications_afdcd068_pwja/editor/momMaterialId_MomMaterialId_MomSpecifications_afdcd068_yz1e":"规格","GridField/momMaterialId_MomMaterialId_MomSpecifications_afdcd068_pwja/editor/TextBox/momMaterialId_MomMaterialId_MomSpecifications_afdcd068_yz1e/placeHolder":"","momInspectionCode_1a11aee7_7uno":"检验编码","GridField/momInspectionCode_1a11aee7_7uno/editor/momInspectionCode_1a11aee7_h46f":"检验编码","GridField/momInspectionCode_1a11aee7_7uno/editor/TextBox/momInspectionCode_1a11aee7_h46f/placeHolder":"","momPhysicallnventory_3a39e77d_wxfx":"实物库存","GridField/momPhysicallnventory_3a39e77d_wxfx/editor/momPhysicallnventory_3a39e77d_p675":"实物库存","GridField/momPhysicallnventory_3a39e77d_wxfx/editor/NumberSpinner/momPhysicallnventory_3a39e77d_p675/placeHolder":"","momPeriodValidity_3dba0d6c_4one":"有效期","GridField/momPeriodValidity_3dba0d6c_4one/editor/momPeriodValidity_3dba0d6c_ac1p":"有效期","GridField/momPeriodValidity_3dba0d6c_4one/editor/DateBox/momPeriodValidity_3dba0d6c_ac1p/placeHolder":"","momOverdueDays_494ffca1_i61t":"超期天数","GridField/momOverdueDays_494ffca1_i61t/editor/momOverdueDays_494ffca1_5f9q":"超期天数","GridField/momOverdueDays_494ffca1_i61t/editor/TextBox/momOverdueDays_494ffca1_5f9q/placeHolder":"","momOverdueIdentification_66668b04_19s1":"超期标识","GridField/momOverdueIdentification_66668b04_19s1/enumData/0":"未处理","GridField/momOverdueIdentification_66668b04_19s1/enumData/1":"已处理"}};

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
      const httpOb = this.http.get("/apps/dgmompt/dgmomgl/web/bo-dgmomglhqybb-front/version.json?v=" + new Date().getTime()).pipe(switchMap((data)=>{
        let currentVersion = null;
        if (data instanceof Array) {
          const versionKey = "overduequerysym/" + langCode + ".json";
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
