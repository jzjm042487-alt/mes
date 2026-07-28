
import { Component, OnInit, Injector, AfterViewInit, OnDestroy, ViewChild, HostBinding, TemplateRef, ElementRef, ViewContainerRef, NgModuleFactory, Input, ComponentRef} from '@angular/core';
import { BehaviorSubject, of, Subject } from 'rxjs';
import { map, filter, switchMap } from 'rxjs/operators';
import { Form, FrameEvent, FrameEventBus, FrameComponent, FARRIS_DEVKIT_FRAME_PROVIDERS, ViewModel, COMMAND_HANDLERS_TOKEN, FRAME_ID, StateMachine, BindingData, Repository, UIState, NgSubscription, Declaration, EXCEPTION_HANDLER, NAMESPACE } from '@farris/devkit';
import { FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS, ComponentManagerService } from '@farris/command-services';
import { KeybindingService } from '@farris/command-services';
import { ActivatedRoute, ParamMap, Router } from '@angular/router';
import { FrmI18nSettingService } from '@gsp-sys/rtf-common';
import { DomSanitizer } from '@angular/platform-browser';

import { FocusInvalidService } from '@farris/command-services';

import { LookupGridComponent } from '@farris/ui-lookup';

import { BefLookupRestService, DefaultComboHttpService } from '@farris/bef';
import { ServerSideToken } from '@farris/ui-lookup';
import { ComboServerSideToken } from '@farris/ui-combo-list';
import { WizardService, FarrisPageDetailComponent } from '@farris/ui-wizard';
import { LocalizationService } from "@farris/command-services";
import { __decorate, __metadata } from 'tslib';

import { Modalcontainer2776dgmomglsympdwhBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDRepository } from '../../models/dgmomglsympdrepository';
import { Modalcontainer2776dgmomglsympdwhLangService } from '../../lang/lang-pipe';

import { Modalcontainer2776dgmomglsympdwhBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer2776dgmomglsympdwhBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer2776dgmomglsympdwhmomReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPickingHandler } from '../../viewmodels/handlers/momreservoirareamomreservoirareamomreservoirareanamelookuppickinghandler';
import { Modalcontainer2776dgmomglsympdwhbasicformviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking1Handler } from '../../viewmodels/handlers/basicformviewmodelmomreservoirareamomreservoirareamomreservoirareanamelookuppicking1handler';
import { DGMOMGLSYMPDWHFrmControllerService as DGMOMGLSYMPDWHFrmControllerService1 } from '../../services/dgmomglsympdwh_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLSYMPDWH-uzyb-component_dgmomglsympdwh_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer2776dgmomglsympdwhDGMOMGLSYMPDRepository },
        Modalcontainer2776dgmomglsympdwhLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLSYMPDWH-uzyb-component_dgmomglsympdwh' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer2776dgmomglsympdwhBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer2776dgmomglsympdwhBasicFormViewmodelUIState },
        DGMOMGLSYMPDWHFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer2776dgmomglsympdwhBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhmomReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPickingHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer2776dgmomglsympdwhbasicformviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking1Handler, multi: true },
]
})
export class Modalcontainer2776dgmomglsympdwhBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta')
    momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta: LookupGridComponent;
            
    @ViewChild('momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432')
    momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432: LookupGridComponent;
            
    @ViewChild('momDesignatedPeopleName_3b056837_q7hr')
    momDesignatedPeopleName_3b056837_q7hr: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer2776dgmomglsympdwhBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer2776dgmomglsympdwhLangService,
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
        this.componentManagerService.appendControl('momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta', this.momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta);
        this.componentManagerService.appendControl('momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432', this.momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432);
        this.componentManagerService.appendControl('momDesignatedPeopleName_3b056837_q7hr', this.momDesignatedPeopleName_3b056837_q7hr);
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
    momReservoirAreaMomReservoirAreaMomReservoirAreaNameFf38c106C432LookupPicking = (data) => {
        return this.viewModel.basicformviewmodelmomReservoirAreaMomReservoirAreaMomReservoirAreaNameLookupPicking1.call(this, data);
    }; 
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWareHouseIdMomWareHouseIdMomWarehouseName6d6ac8a1emtaDialogTitle = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta/dialogTitle", this.lang, "");
    momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta_PlaceHolder = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_LookupEdit/momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emta/placeHolder", this.lang, "");
    momWareHouseId_MomWareHouseId_MomWarehouseName_6d6ac8a1_emtaQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomReservoirAreaMomReservoirAreaMomReservoirAreaNameff38c106c432DialogTitle = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432/dialogTitle", this.lang, "");
    momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432_PlaceHolder = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_LookupEdit/momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432/placeHolder", this.lang, "");
    momReservoirArea_MomReservoirArea_MomReservoirAreaName_ff38c106_c432QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomDesignatedPeopleName3b056837q7hrDialogTitle = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_LookupEdit/momDesignatedPeopleName_3b056837_q7hr/dialogTitle", this.lang, "");
    momDesignatedPeopleName_3b056837_q7hr_PlaceHolder = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_LookupEdit/momDesignatedPeopleName_3b056837_q7hr/placeHolder", this.lang, "");
    momDesignatedPeopleName_3b056837_q7hrQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momTaskCode_4070cecb_0cmd_PlaceHolder = this.langService.transform("modalcontainer_2776_dgmomglsympdwh_TextBox/momTaskCode_4070cecb_0cmd/placeHolder", this.lang, "");
}