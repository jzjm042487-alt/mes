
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

import { Modalcontainer1923dgmomglykrwcardBasicFormViewmodel } from '../../viewmodels/basicformviewmodel';
import { Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWRepository } from '../../models/dgmomglykrwrepository';
import { Modalcontainer1923dgmomglykrwcardLangService } from '../../lang/lang-pipe';

import { Modalcontainer1923dgmomglykrwcardBasicFormViewmodelForm } from '../../viewmodels/form/basicformviewmodelform';
import { Modalcontainer1923dgmomglykrwcardBasicFormViewmodelUIState } from '../../viewmodels/uistate/basicformviewmodeluistate';
import { Modalcontainer1923dgmomglykrwcardmomWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChangingHandler } from '../../viewmodels/handlers/momwarehouseidmomwarehouseidmomwarehousenamefieldvaluechanginghandler';
import { Modalcontainer1923dgmomglykrwcardbasicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging1Handler } from '../../viewmodels/handlers/basicformviewmodelmomwarehouseidmomwarehouseidmomwarehousenamefieldvaluechanging1handler';
import { DGMOMGLYKRWCardFrmControllerService as DGMOMGLYKRWCardFrmControllerService1 } from '../../services/dgmomglykrwcard_frm_controller';

@Component({
    selector: 'app-basicformcomponent',
    templateUrl: './basicformcomponent.html',
    styleUrls: ['./basicformcomponent.scss'],
    providers: [
        FARRIS_DEVKIT_FRAME_PROVIDERS,
        FARRIS_COMMAND_SERVICE_FRAME_PROVIDERS,
        { provide: FRAME_ID, useValue: 'DGMOMGLYKRWCard-uvlr-component_dgmomglykrwcard_basic-form-component' },
        { provide: BindingData, useClass: BindingData },
        { provide: Repository, useExisting: Modalcontainer1923dgmomglykrwcardDGMOMGLYKRWRepository },
        Modalcontainer1923dgmomglykrwcardLangService,
        { provide: NAMESPACE, useValue: 'DGMOMGLYKRWCard-uvlr-component_dgmomglykrwcard' },
    
        { provide: ServerSideToken, useClass: BefLookupRestService },
        { provide: ComboServerSideToken, useClass: DefaultComboHttpService },
        { provide: Form, useClass: Modalcontainer1923dgmomglykrwcardBasicFormViewmodelForm },
        { provide: UIState, useClass: Modalcontainer1923dgmomglykrwcardBasicFormViewmodelUIState },
        DGMOMGLYKRWCardFrmControllerService1,
        { provide: ViewModel, useClass: Modalcontainer1923dgmomglykrwcardBasicFormViewmodel },
        { provide: EXCEPTION_HANDLER, useValue: null },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardmomWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChangingHandler, multi: true },
        { provide: COMMAND_HANDLERS_TOKEN, useClass: Modalcontainer1923dgmomglykrwcardbasicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging1Handler, multi: true },
]
})
export class Modalcontainer1923dgmomglykrwcardBasicFormComponent extends FrameComponent implements OnInit, AfterViewInit, OnDestroy {
    @ViewChild('momWarehouseId_MomWarehouseId_MomWarehouseName_8fb5d97a_xee2')
    momWarehouseId_MomWarehouseId_MomWarehouseName_8fb5d97a_xee2: LookupGridComponent;
            
    @ViewChild('momEmployeeld_MomEmployeeld_Name_a4417995_841z')
    momEmployeeld_MomEmployeeld_Name_a4417995_841z: LookupGridComponent;
            
    @ViewChild('momClassesId_MomClassesId_MomClassesName_8f6408d1_zakz')
    momClassesId_MomClassesId_MomClassesName_8f6408d1_zakz: LookupGridComponent;
            

    @HostBinding('class')
    cls = 'f-struct-wrapper ';
    public viewModel: Modalcontainer1923dgmomglykrwcardBasicFormViewmodel;
    lang: string ="";
    size: any = {};
    enabledLanguageList: any[] = [];
    constructor(
        private wizardSer: WizardService,
        private keybindingService: KeybindingService,
        private langService: Modalcontainer1923dgmomglykrwcardLangService,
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
        this.componentManagerService.appendControl('momWarehouseId_MomWarehouseId_MomWarehouseName_8fb5d97a_xee2', this.momWarehouseId_MomWarehouseId_MomWarehouseName_8fb5d97a_xee2);
        this.componentManagerService.appendControl('momEmployeeld_MomEmployeeld_Name_a4417995_841z', this.momEmployeeld_MomEmployeeld_Name_a4417995_841z);
        this.componentManagerService.appendControl('momClassesId_MomClassesId_MomClassesName_8f6408d1_zakz', this.momClassesId_MomClassesId_MomClassesName_8f6408d1_zakz);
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
    momWarehouseIdMomWarehouseIdMomWarehouseName8fb5d97aXee2LookupPicking = (data) => {
        return this.viewModel.basicformviewmodelmomWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging1.call(this, data);
    }; 
    tabsToolbarStates = new BehaviorSubject({});
    tabsToolbarVisibleStates = new BehaviorSubject({});
    SectionbasicformsectionMainTitle = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_Section/basic-form-section/mainTitle", this.lang, "基本信息");
    SectionbasicformsectionSubTitle = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_Section/basic-form-section/subTitle", this.lang, "");
    LookupEditmomWarehouseIdMomWarehouseIdMomWarehouseName8fb5d97axee2DialogTitle = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_8fb5d97a_xee2/dialogTitle", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_8fb5d97a_xee2_PlaceHolder = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_LookupEdit/momWarehouseId_MomWarehouseId_MomWarehouseName_8fb5d97a_xee2/placeHolder", this.lang, "");
    momWarehouseId_MomWarehouseId_MomWarehouseName_8fb5d97a_xee2QuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomEmployeeldMomEmployeeldNamea4417995841zDialogTitle = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_LookupEdit/momEmployeeld_MomEmployeeld_Name_a4417995_841z/dialogTitle", this.lang, "");
    momEmployeeld_MomEmployeeld_Name_a4417995_841z_PlaceHolder = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_LookupEdit/momEmployeeld_MomEmployeeld_Name_a4417995_841z/placeHolder", this.lang, "");
    momEmployeeld_MomEmployeeld_Name_a4417995_841zQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    LookupEditmomClassesIdMomClassesIdMomClassesName8f6408d1zakzDialogTitle = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_LookupEdit/momClassesId_MomClassesId_MomClassesName_8f6408d1_zakz/dialogTitle", this.lang, "");
    momClassesId_MomClassesId_MomClassesName_8f6408d1_zakz_PlaceHolder = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_LookupEdit/momClassesId_MomClassesId_MomClassesName_8f6408d1_zakz/placeHolder", this.lang, "");
    momClassesId_MomClassesId_MomClassesName_8f6408d1_zakzQuickSelect = {
        "enable": false,
        "showItemsCount": 10,
        "showMore": true
    }
    momTaskTime_0a691476_mgm3_PlaceHolder = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_DateBox/momTaskTime_0a691476_mgm3/placeHolder", this.lang, "");
    momTansferTime_21f4ff05_defw_PlaceHolder = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_DateBox/momTansferTime_21f4ff05_defw/placeHolder", this.lang, "");
    momTaskNumber_475e26f2_1xln_PlaceHolder = this.langService.transform("modalcontainer_1923_dgmomglykrwcard_TextBox/momTaskNumber_475e26f2_1xln/placeHolder", this.lang, "");
}