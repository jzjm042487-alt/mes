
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

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer7658reportdevicewinBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer7658reportdevicewinDGMOMGLSCZXBZBGRepository } from '../../models/dgmomglsczxbzbgrepository';
import { Modalcontainer7658reportdevicewinLangService } from '../../lang/lang-pipe';

import { Modalcontainer7658reportdevicewinBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer7658reportdevicewinBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer7658reportdevicewinbasicformviewmodelbuttonClick1Handler } from '../../viewmodels/handlers/basicformviewmodelbuttonclick1handler';
import { ReportDevicewinFrmControllerService as ReportDevicewinFrmControllerService1 } from '../../services/reportdevicewin_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'ReportDevicewin-0qsy-component_reportdevicewin_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer7658reportdevicewinDGMOMGLSCZXBZBGRepository },
        Modalcontainer7658reportdevicewinLangService,
        { provide: NAMESPACE, useValue: 'ReportDevicewin-0qsy-component_reportdevicewin' },        
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer7658reportdevicewinBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer7658reportdevicewinBasicFormViewmodelUIState },
        ReportDevicewinFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer7658reportdevicewinBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer7658reportdevicewinbasicformviewmodelbuttonClick1Handler, multi: true },
        ]
})
export class Modalcontainer7658reportdevicewinBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer7658reportdevicewinBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer7658reportdevicewinLangService,
        private route: ActivatedRoute,
        private router: Router,
        private rootElement: ElementRef,
        private localizationService: LocalizationService,
        private frmI18nSettingService: FrmI18nSettingService,
        private focusInvalidService: FocusInvalidService,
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
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_7658_reportdevicewin_Section/basic-form-section/mainTitle", this.lang, "报工弹窗");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_7658_reportdevicewin_Section/basic-form-section/subTitle", this.lang, "");

    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_37sw_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_NumericBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty_128ee0fd_37sw/placeHolder", this.lang, "");
    momDispatchOrderDetailMomDispatchOrderDetailDispatchOrderIdQty128ee0fd37swTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 0,
    }
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum_04192d9b_szny_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_NumericBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_finishedNum_04192d9b_szny/placeHolder", this.lang, "");
    momDispatchOrderDetailMomDispatchOrderDetailDispatchOrderIdFinishedNum04192d9bSznyTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 2,
    }
    reportingEquipment_d0639be3_74zf_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_NumericBox/reportingEquipment_d0639be3_74zf/placeHolder", this.lang, "");
    reportingEquipmentD0639be374zfTextOptions = {
        "type": "number",
        "useThousands": true,
        "precision": 0,
    }
    productionLineInfo_ecbc306f_evym_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/productionLineInfo_ecbc306f_evym/placeHolder", this.lang, "");
    productionLineName_375c4167_hwiq_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/productionLineName_375c4167_hwiq/placeHolder", this.lang, "");
    productionLineId_fe15a0d6_m3n1_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/productionLineId_fe15a0d6_m3n1/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName_901f395b_34ek_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName_901f395b_34ek/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_b2bde697_viix_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber_b2bde697_viix/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_cmh4_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName_938eac65_cmh4/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_5650d396_k3kf_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber_5650d396_k3kf/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_10d3b501_ufnq_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName_10d3b501_ufnq/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_a220e3b2_68hm_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber_a220e3b2_68hm/placeHolder", this.lang, "");
    executeProcess_48bf4863_9c5r_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/executeProcess_48bf4863_9c5r/placeHolder", this.lang, "");
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo_9b22c5b3_hqvo_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo_9b22c5b3_hqvo/placeHolder", this.lang, "");
    momCompletedQuantNo_142ffdd9_fzhb_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/momCompletedQuantNo_142ffdd9_fzhb/placeHolder", this.lang, "");
    momBinBarCode_f49fab7f_sybo_PlaceHolder = this.langService.transform("modalcontainer_7658_reportdevicewin_TextBox/momBinBarCode_f49fab7f_sybo/placeHolder", this.lang, "");
}