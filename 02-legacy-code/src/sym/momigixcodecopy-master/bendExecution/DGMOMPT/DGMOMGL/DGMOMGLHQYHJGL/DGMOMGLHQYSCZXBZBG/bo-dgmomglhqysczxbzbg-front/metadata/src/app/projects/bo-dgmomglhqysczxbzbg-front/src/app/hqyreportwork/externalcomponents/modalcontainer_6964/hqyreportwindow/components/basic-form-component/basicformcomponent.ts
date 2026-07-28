
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, FORM_METADATA_ID_TOKEN, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';
import { WEBAPI_PREFIX_TOKEN } from '@farris/ui-common';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer6964hqyreportwindowBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGRepository } from '../../models/dgmomglsczxbzbgrepository';
import { Modalcontainer6964hqyreportwindowLangService } from '../../lang/lang-pipe';

import { Modalcontainer6964hqyreportwindowBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer6964hqyreportwindowBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer6964hqyreportwindowbasicformviewmodelinitData_11Handler } from '../../viewmodels/handlers/basicformviewmodelinitdata_11handler';
import { Modalcontainer6964hqyreportwindowmomCompletedQuantNoFieldValueChangedHandler } from '../../viewmodels/handlers/momcompletedquantnofieldvaluechangedhandler';
import { Modalcontainer6964hqyreportwindowmomCompletedQuantNoFieldValueChanged2Handler } from '../../viewmodels/handlers/momcompletedquantnofieldvaluechanged2handler';
import { Modalcontainer6964hqyreportwindowbasicformviewmodelmomCompletedQuantNoFieldValueChanged21Handler } from '../../viewmodels/handlers/basicformviewmodelmomcompletedquantnofieldvaluechanged21handler';
import { HqyReportWindowFrmControllerService as HqyReportWindowFrmControllerService1 } from '../../services/hqyreportwindow_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'HqyReportWindow-cjw8-component_hqyreportwindow_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer6964hqyreportwindowDGMOMGLSCZXBZBGRepository },
        Modalcontainer6964hqyreportwindowLangService,
        { provide: NAMESPACE, useValue: 'HqyReportWindow-cjw8-component_hqyreportwindow' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer6964hqyreportwindowBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer6964hqyreportwindowBasicFormViewmodelUIState },
        HqyReportWindowFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer6964hqyreportwindowBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowbasicformviewmodelinitData_11Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowmomCompletedQuantNoFieldValueChangedHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowmomCompletedQuantNoFieldValueChanged2Handler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer6964hqyreportwindowbasicformviewmodelmomCompletedQuantNoFieldValueChanged21Handler, multi: true },
        ]
})
export class Modalcontainer6964hqyreportwindowBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momClassesId_MomClassesId_MomClassesName_f7f40355_7xlq')
    momClassesId_MomClassesId_MomClassesName_f7f40355_7xlq: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer6964hqyreportwindowBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer6964hqyreportwindowLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
        private componentManagerService: ComponentManagerService,
        private sanitizer: DomSanitizer,
        public injector: Injector
    ) {
        super(injector);
        this.lang = localStorage.getItem('languageCode') || "zh-CHS";
        this.viewModel.verifycationChanged.subscribe((verifyInformations: any) => {
            this.focusInvalidService.focusInvalidInput(verifyInformations, this.rootElement);
        });

        if (this.frmI18nSettingService) {
            const i18nSetting = this.frmI18nSettingService.getSetting();
            if (i18nSetting && i18nSetting.languages && i18nSetting.languages.length > 0) {
                i18nSetting.languages.forEach((item) => {
                    this.enabledLanguageList.push({
                        code: item.code,
                        name: item.name
                    });
                });
            } else {
                console.warn("get current enable languages is null. if this occurs,please ensure the form into the framework.");
                this.enabledLanguageList.push({ "code": "en", "name": "English" });
                this.enabledLanguageList.push({ "code": "zh-CHS", "name": "中文简体" });
            }
        }
    }
    ngOnInit() {
            
        if (this.keybindingService) {
            this.viewModel.keybindingMap.forEach((keyBinding, method) => {
                this.keybindingService.register(keyBinding, () => {
                    return this.viewModel[method]();
                });
            });
        }
        this.onFormLoad(); 
    }

    ngAfterViewInit(): void {
        super.ngAfterViewInit();
        this.componentManagerService.appendControl('momClassesId_MomClassesId_MomClassesName_f7f40355_7xlq', this.momClassesId_MomClassesId_MomClassesName_f7f40355_7xlq);
    }

    ngOnDestroy(): void {
        // 增加表单的自我销毁
        this.context.dispose && this.context.dispose();
        this.context = null;
        this.subscription = null;
        this.declaration = null;
        this.wizardSer = null;
        this.keybindingService = null;
        this.langService = null;
        this.route = null;
        this.router = null;
        this.rootElement = null;
        this.localizationService = null;
        this.frmI18nSettingService = null;
        
        this.focusInvalidService = null;
        this.sanitizer = null;
        this.injector = null;
        this.enabledLanguageList = [];

    }

    handleSizeChange(size: any) {
        this.size = size;
    } 

    public onFormLoad() {
    } 
    tabsToolbarStates = {
    };
    tabsToolbarVisibleStates = {
    };
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_6964_hqyreportwindow_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_6964_hqyreportwindow_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomClassesIdMomClassesIdMomClassesNamef7f403557xlqDialogTitle = this.langService.transform("modalcontainer_6964_hqyreportwindow_LookupEdit/momClassesId_MomClassesId_MomClassesName_f7f40355_7xlq/dialogTitle", this.lang, "");
    momClassesId_MomClassesId_MomClassesName_f7f40355_7xlq_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_LookupEdit/momClassesId_MomClassesId_MomClassesName_f7f40355_7xlq/placeHolder", this.lang, "");
    momClassesId_MomClassesId_MomClassesName_f7f40355_7xlqQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }

    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour_bd02a2ed_i1o6_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_NumericBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour_bd02a2ed_i1o6/placeHolder", this.lang, "");
    momDispatchOrderDetailMomDispatchOrderDetailDispatchOrderIdSingleManHourBd02a2edI1o6TextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 4,
    }
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour_36421430_u29d_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_NumericBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour_36421430_u29d/placeHolder", this.lang, "");
    momDispatchOrderDetailMomDispatchOrderDetailDispatchOrderIdBaseTotalManHour36421430U29dTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 4,
    }
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour_bb0f5a91_gknv_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_NumericBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour_bb0f5a91_gknv/placeHolder", this.lang, "");
    momDispatchOrderDetailMomDispatchOrderDetailDispatchOrderIdQuasiManHourBb0f5a91GknvTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 4,
    }
    momDispatchOrderDetail_MomDispatchOrderDetail_planDate_b60c24fb_nqgt_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_DateBox/momDispatchOrderDetail_MomDispatchOrderDetail_planDate_b60c24fb_nqgt/placeHolder", this.lang, "");
    momEndTime_55b720f1_awr7_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_DateBox/momEndTime_55b720f1_awr7/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_353dce02_t7ba_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_353dce02_t7ba/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_ca500285_bhup_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_ca500285_bhup/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_fb409526_g5c2_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_fb409526_g5c2/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_da0dd217_czf5_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_da0dd217_czf5/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification_MomSpecification_91c8779c_w0al_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification_MomSpecification_91c8779c_w0al/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_teamId_MomTeamName_940c4b45_wghz_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_teamId_MomTeamName_940c4b45_wghz/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName_0eee1599_ofr2_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName_0eee1599_ofr2/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber_5b07ccd0_k70w_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber_5b07ccd0_k70w/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent_7e83c436_08t2_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent_7e83c436_08t2/placeHolder", this.lang, "");
    momCompletedQuantNo_9e98d080_snh0_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_TextBox/momCompletedQuantNo_9e98d080_snh0/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo_ca7024e6_e01j_PlaceHolder = this.langService.transform("modalcontainer_6964_hqyreportwindow_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo_ca7024e6_e01j/placeHolder", this.lang, "");
}